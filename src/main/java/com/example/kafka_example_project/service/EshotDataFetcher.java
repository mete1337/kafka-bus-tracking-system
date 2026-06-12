package com.example.kafka_example_project.service;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClientException;
import org.springframework.web.client.RestTemplate;

import com.example.kafka_example_project.model.EshotVehicleDto;
import com.example.kafka_example_project.model.EshotVehicleResponseDto;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.ObjectMapper;

@Service
public class EshotDataFetcher {

    private final KafkaProducerService kafkaProducerService;
    private final RestTemplate restTemplate = new RestTemplate();
    private final ObjectMapper objectMapper = new ObjectMapper();

    private final String eshotApiUrl = "https://openapi.izmir.bel.tr/api/iztek/hatotobuskonumlari/963";

    public EshotDataFetcher(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

    @Scheduled(fixedRate = 10000)
    public void fetchEshotData() {
        try {
            EshotVehicleResponseDto response = restTemplate.getForObject(eshotApiUrl, EshotVehicleResponseDto.class);

            if (response != null && response.getHatOtobusKonumlari() != null) {

                // 2. İŞTE O ARADIĞIN DTO'LU FOR DÖNGÜSÜ:
                // Listenin içindeki her bir otobüsü sırayla "item" değişkenine atıyoruz
                for (EshotVehicleDto item : response.getHatOtobusKonumlari()) {

                    // 3. O anki tek bir otobüsün verisini ufak bir JSON String'ine çeviriyoruz
                    String otobusJson = objectMapper.writeValueAsString(item);

                    // 4. Kuryemizi çağırıp Kafka'ya tek tek fırlatıyoruz!
                    // Key olarak otobüsün ID'sini (Örn: "Otobus-2193") veriyoruz ki sıralı gitsin.
                    kafkaProducerService.sendMessage("Otobus-" + item.getOtobusId(), otobusJson);
                }

                System.out.println("✅ Listedeki tüm otobüsler tek tek Kafka'ya postalandı.");
            }
        } catch (JsonProcessingException | RestClientException e) {
            System.err.println("Belediye verisi çekilirken hata oluştu: " + e.getMessage());
        }
    }

}
