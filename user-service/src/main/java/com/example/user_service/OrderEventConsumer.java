package com.example.user_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventConsumer {

    @KafkaListener(topics = "order-events", groupId = "user-group")
    public void consume(String message) {
        System.out.println("📥 Kafka received: " + message);
    }
}
