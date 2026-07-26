package com.payments.TransactionRecontilliation.services;

import org.springframework.stereotype.Service;

@Service
public class GetStatus {
    public String getStatus() {
        return "System status: OK";
    }
}
