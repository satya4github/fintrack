package com.fintrack.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api/v1")
public class ShutdownController {

    private static final Logger log = LoggerFactory.getLogger(ShutdownController.class);

    private final ApplicationContext context;

    public ShutdownController(ApplicationContext context) {
        this.context = context;
    }

    @PostMapping("/shutdown")
    public ResponseEntity<Map<String, String>> shutdown() {
        log.info("Shutdown requested via API");
        new Thread(() -> {
            try {
                Thread.sleep(500);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            SpringApplication.exit(context, () -> 0);
        }).start();
        return ResponseEntity.ok(Map.of("message", "Shutting down..."));
    }
}
