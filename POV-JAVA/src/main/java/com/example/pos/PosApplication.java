package com.example.pos;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class PosApplication {
    public static void main(String[] args) {
        SpringApplication.run(PosApplication.class, args);
    }

    @GetMapping("/")
    public String home() {
        return "Hello from POV-JAVA CI/CD Pipeline (Jenkins + Docker + GitHub + ngrok)";
    }
}
