package com.example.kafka_example_project.config;

import org.springframework.context.annotation.Configuration;
import org.springframework.web.socket.config.annotation.EnableWebSocket;
import org.springframework.web.socket.config.annotation.WebSocketConfigurer;
import org.springframework.web.socket.config.annotation.WebSocketHandlerRegistry;

import com.example.kafka_example_project.config.handler.CargoWebSocketHandler;

@Configuration
@EnableWebSocket
public class WebSocketConfig implements WebSocketConfigurer {

    private final CargoWebSocketHandler cargoWebSocketHandler;

    public WebSocketConfig(CargoWebSocketHandler cargoWebSocketHandler) {
        this.cargoWebSocketHandler = cargoWebSocketHandler;
    }

    @Override
    public void registerWebSocketHandlers(WebSocketHandlerRegistry registry) {
        registry.addHandler(cargoWebSocketHandler, "/cargo-live").setAllowedOrigins("*");
    }
}
