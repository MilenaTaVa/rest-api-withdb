package com.example.restapiwithdb.controller;

import com.example.restapiwithdb.entity.User;
import com.example.restapiwithdb.repository.UserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@Slf4j
@RestController
@RequestMapping("/user")
public class UserController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/add")
    public String addUser(@RequestBody User user) {
        log.info("New user: " + userRepository.save(user));
        return "The user has been added: " + user;
    }

    @GetMapping("/test")
    public String test() {
        return "User controller is working!";
    }
}
