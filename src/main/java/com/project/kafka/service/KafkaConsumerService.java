package com.project.kafka.service;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaConsumerService.class);

    @KafkaListener(topics = "${app.kafka.topic}")
    public void consumeMessage(String message) {
        // Print to console as requested
        System.out.println("Received message: " + message);
        logger.info("Consumed message: {}", message);
    }
}
