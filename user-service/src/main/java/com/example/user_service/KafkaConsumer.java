package com.example.user_service;

import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumer {

    @KafkaListener(topics = "order-topic", groupId = "user-group")
    public void consume(String message) {
        System.out.println("📥 Kafka received: " + message);
    }
}
