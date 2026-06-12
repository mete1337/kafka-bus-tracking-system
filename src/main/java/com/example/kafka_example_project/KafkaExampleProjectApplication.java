package com.example.kafka_example_project;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@EnableScheduling
@SpringBootApplication
public class KafkaExampleProjectApplication {

    public static void main(String[] args) {
        SpringApplication.run(KafkaExampleProjectApplication.class, args);
    }

}
