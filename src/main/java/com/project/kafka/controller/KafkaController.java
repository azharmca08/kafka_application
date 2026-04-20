package com.project.kafka.controller;

import com.project.kafka.model.Message;
import com.project.kafka.service.KafkaProducerService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/kafka")
public class KafkaController {

    @Autowired
    private KafkaProducerService kafkaProducerService;

    @PostMapping("/send")
    public ResponseEntity<String> sendMessage(@RequestBody Message message) {
        kafkaProducerService.sendMessage(message);
        return ResponseEntity.ok("Message sent successfully");
    }

    @PostMapping("/send-simple")
    public ResponseEntity<String> sendSimpleMessage(@RequestParam String message) {
        kafkaProducerService.sendSimpleMessage(message);
        return ResponseEntity.ok("Simple message sent successfully");
    }

    @GetMapping("/test")
    public ResponseEntity<String> testConnection() {
        kafkaProducerService.sendSimpleMessage("Test message at " + System.currentTimeMillis());
        return ResponseEntity.ok("Test message sent to Kafka topic");
    }
}
