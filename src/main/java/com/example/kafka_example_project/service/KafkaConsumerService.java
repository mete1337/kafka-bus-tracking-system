package com.example.kafka_example_project.service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.example.kafka_example_project.config.handler.CargoWebSocketHandler;
import com.example.kafka_example_project.model.CargoTelemetry;
import com.example.kafka_example_project.model.EshotVehicleDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class KafkaConsumerService {

    private final CargoWebSocketHandler webSocketHandler;
    private final ObjectMapper objectMapper; // JSON dönüştürücümüz

    public KafkaConsumerService(CargoWebSocketHandler webSocketHandler, ObjectMapper objectMapper) {
        this.webSocketHandler = webSocketHandler;
        this.objectMapper = objectMapper;
    }

    // Kafka'daki "logistic-telemetry" topic'ini canlı olarak dinliyoruz
    @KafkaListener(topics = "${app.kafka.topic-name}", groupId = "cargo-tracking-group")
    public void consumeTelemetry(String message) {
        try {
            // 1. ADIM: Kafka'dan gelen tek bir otobüsün ham JSON string'ini tekil DTO'muza çeviriyoruz
            EshotVehicleDto otobusDto = objectMapper.readValue(message, EshotVehicleDto.class);

            if (otobusDto == null) {
                return;
            }

            // 2. ADIM: Hatalı GPS verilerini filtrele (0 olan sinyalleri haritaya gönderme)
            if ("0".equals(otobusDto.getKoorX()) || "0".equals(otobusDto.getKoorY())) {
                return; // Bu hatalı mesajı pas geç, metottan çık
            }

            // 3. ADIM: VERİ TEMİZLİĞİ (Virgülleri noktaya çevirip Double yapıyoruz)
            double latitude = Double.parseDouble(otobusDto.getKoorX().replace(",", "."));
            double longitude = Double.parseDouble(otobusDto.getKoorY().replace(",", "."));

            String carName = "Otobüs-" + otobusDto.getOtobusId();

            // 4. ADIM: Haritamızın (Frontend) tanıdığı ortak standart modelimize paketliyoruz
            CargoTelemetry temizVeri = new CargoTelemetry(carName, latitude, longitude);

            // 5. ADIM: Temizlenen veriyi tekrar JSON String yapıp WebSocket tüneline üflüyoruz!
            String jsonLiveMessage = objectMapper.writeValueAsString(temizVeri);
            webSocketHandler.broadcastMessage(jsonLiveMessage);

            System.out.println("🚌 Kafka'dan " + carName + " alındı, temizlendi ve haritaya üflendi!");

        } catch (JsonProcessingException | NumberFormatException e) {
            System.err.println("❌ Kafka'dan gelen otobüs verisi işlenirken hata oluştu: " + e.getMessage());
        }
    }
}
