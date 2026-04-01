package com.anderson.kafkapratica;

import static org.assertj.core.api.Assertions.assertThat;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.jsonPath;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;

import java.util.concurrent.TimeUnit;

import com.anderson.kafkapratica.service.KafkaConsumerService;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.kafka.test.context.EmbeddedKafka;
import org.springframework.test.context.TestPropertySource;
import org.springframework.test.web.servlet.MockMvc;

@SpringBootTest
@AutoConfigureMockMvc
@EmbeddedKafka(partitions = 1, topics = {"mensagens-topic"})
@TestPropertySource(properties = {
        "spring.kafka.bootstrap-servers=${spring.embedded.kafka.brokers}",
        "app.kafka.topic=mensagens-topic",
        "spring.kafka.consumer.group-id=mensagens-group",
        "spring.kafka.consumer.auto-offset-reset=earliest"
})
class KafkaPraticaApplicationTests {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private KafkaConsumerService kafkaConsumerService;

    @BeforeEach
    void setUp() {
        kafkaConsumerService.resetLatch();
    }

    @Test
    void shouldSendAndConsumeMessageSuccessfully() throws Exception {
        String payload = "{\"message\":\"Olá Kafka!\"}";

        mockMvc.perform(post("/api/messages")
                        .contentType("application/json")
                        .content(payload))
                .andExpect(status().isAccepted())
                .andExpect(jsonPath("$.status").value("Mensagem enviada com sucesso para o Kafka."))
                .andExpect(jsonPath("$.message").value("Olá Kafka!"));

        boolean consumed = kafkaConsumerService.awaitMessage(10, TimeUnit.SECONDS);

        assertThat(consumed).isTrue();
        assertThat(kafkaConsumerService.getLastConsumedMessage()).isEqualTo("Olá Kafka!");

        mockMvc.perform(get("/api/messages/last-consumed"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.lastConsumedMessage").value("Olá Kafka!"));
    }
}
