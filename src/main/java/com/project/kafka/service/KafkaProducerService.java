package com.project.kafka.service;

import com.project.kafka.config.KafkaConfig;
import com.project.kafka.model.Message;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class KafkaProducerService {

    private static final Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    @Autowired
    private KafkaConfig kafkaConfig;

    @Autowired
    private ObjectMapper objectMapper;

    public void sendMessage(Message message) {
        try {
            String messageJson = objectMapper.writeValueAsString(message);
            logger.info("Sending message to topic {}: {}", kafkaConfig.getTopic(), messageJson);
            kafkaTemplate.send(kafkaConfig.getTopic(), messageJson);
        } catch (Exception e) {
            logger.error("Error sending message: {}", e.getMessage());
        }
    }

    public void sendSimpleMessage(String content) {
        Message message = new Message(content, "Producer");
        sendMessage(message);
    }
}
