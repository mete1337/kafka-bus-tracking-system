package com.example.kafka_example_project.service;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    @Value("${app.kafka.topic-name}")
    private String topicName;

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public KafkaProducerService(KafkaTemplate<String, Object> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void sendMessage(String key, String jsonMessage) {
        kafkaTemplate.send(topicName, key, jsonMessage);
        System.out.println("Message sent to Kafka topic: " + topicName + " with key: " + key + " and message: " + jsonMessage);
    }

}
