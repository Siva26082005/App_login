package com.student.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Student {
    @GetMapping("/")
    public String home() {
        return "Spring Boot is Working!";
    }
}
