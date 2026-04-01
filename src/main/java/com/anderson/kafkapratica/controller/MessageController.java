package com.anderson.kafkapratica.controller;

import java.util.Map;

import com.anderson.kafkapratica.dto.MessageRequest;
import com.anderson.kafkapratica.service.KafkaConsumerService;
import com.anderson.kafkapratica.service.KafkaProducerService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/messages")
public class MessageController {

    private final KafkaProducerService kafkaProducerService;
    private final KafkaConsumerService kafkaConsumerService;

    public MessageController(KafkaProducerService kafkaProducerService,
                             KafkaConsumerService kafkaConsumerService) {
        this.kafkaProducerService = kafkaProducerService;
        this.kafkaConsumerService = kafkaConsumerService;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> sendMessage(@Valid @RequestBody MessageRequest request) {
        kafkaProducerService.sendMessage(request.getMessage());
        return ResponseEntity.status(HttpStatus.ACCEPTED)
                .body(Map.of(
                        "status", "Mensagem enviada com sucesso para o Kafka.",
                        "message", request.getMessage()
                ));
    }

    @GetMapping("/last-consumed")
    public ResponseEntity<Map<String, String>> getLastConsumedMessage() {
        String lastMessage = kafkaConsumerService.getLastConsumedMessage();
        return ResponseEntity.ok(Map.of(
                "lastConsumedMessage", lastMessage == null ? "Nenhuma mensagem consumida ainda." : lastMessage
        ));
    }
}
