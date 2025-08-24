package com.example.restapiwithdb.controller;

import com.example.restapiwithdb.entity.User;
import com.example.restapiwithdb.kafka.KafkaProducerService;
import com.example.restapiwithdb.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/kafka")
@RequiredArgsConstructor
public class KafkaUserController {

    private final UserRepository userRepository;
    private final KafkaProducerService kafkaProducerService;

    @PostMapping("/add")
    public String addUser(@RequestBody User user) {
        User savedUser = userRepository.save(user);
        kafkaProducerService.sendUserCreatedEvent(savedUser);
        return "The user has been added: " + savedUser;
    }
}
