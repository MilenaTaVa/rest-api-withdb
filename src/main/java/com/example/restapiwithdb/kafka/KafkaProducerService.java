package com.example.restapiwithdb.kafka;

import com.example.restapiwithdb.entity.User;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Slf4j
@Service
@RequiredArgsConstructor
public class KafkaProducerService {

    @Value("${spring.kafka.topic.name}")
    private String userTopic;

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void sendUserCreatedEvent(User user) {
        kafkaTemplate.send(userTopic, "user-created", user);
        log.info("Sent user created event to topic '{}': {}", userTopic, user);
    }
}
