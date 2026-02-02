package com.example.order_service;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final UserClient userClient;
    private final KafkaProducer kafkaProducer;

    public HelloController(UserClient userClient, KafkaProducer kafkaProducer) {
        this.userClient = userClient;
        this.kafkaProducer = kafkaProducer;
    }

    @GetMapping("/order/{userId}")
    public String placeOrder(@PathVariable String userId) {
        String user = userClient.getUser(userId);
        kafkaProducer.sendMessage("Order placed for " + user);
        return "Order placed for " + user;
    }
}