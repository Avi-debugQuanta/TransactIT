package com.payments.TransactionRecontilliation.controller;

import java.util.Map;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import com.payments.TransactionRecontilliation.services.GetStatus;
@RestController
public class HealthController {

    private final GetStatus GetStatus;
    
    public HealthController(GetStatus GetStatus) {
        this.GetStatus = GetStatus; 
    }
    @GetMapping("/health")
    public Map<String, String> healthCheck() {
        return Map.of("status", GetStatus.getStatus());
    }
}
