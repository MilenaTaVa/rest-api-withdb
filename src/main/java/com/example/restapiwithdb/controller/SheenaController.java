package com.example.restapiwithdb.controller;

import com.example.restapiwithdb.entity.User;
import com.example.restapiwithdb.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/sheena")
public class SheenaController {

    @Autowired
    private UserRepository userRepository;

    @PostMapping("/post")
    public String methodWithPost(@RequestBody String requestBody) {
        return "Your request: " + requestBody;
    }

    @GetMapping
    public String methodWithGet() {
        return "Все OK";
    }

    @PostMapping("/add")
    public void addNewUser(@RequestBody User user) {
        userRepository.save(user);
    }

    @PostMapping("/test")
    public String testPost() {
        return "POST works!";
    }
}
