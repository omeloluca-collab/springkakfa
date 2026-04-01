package com.anderson.kafkapratica.service;

import java.util.concurrent.CountDownLatch;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
public class KafkaConsumerService {

    private static final Logger log = LoggerFactory.getLogger(KafkaConsumerService.class);

    private final AtomicReference<String> lastConsumedMessage = new AtomicReference<>();
    private volatile CountDownLatch latch = new CountDownLatch(1);

    @KafkaListener(topics = "${app.kafka.topic}", groupId = "${spring.kafka.consumer.group-id}")
    public void consume(String message) {
        lastConsumedMessage.set(message);
        log.info("Mensagem recebida do Kafka: {}", message);
        latch.countDown();
    }

    public String getLastConsumedMessage() {
        return lastConsumedMessage.get();
    }

    public void resetLatch() {
        latch = new CountDownLatch(1);
    }

    public boolean awaitMessage(long timeout, TimeUnit unit) throws InterruptedException {
        return latch.await(timeout, unit);
    }
}
