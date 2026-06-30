package com.example.resilience4jdemo.model;

public record PaymentResponse(
        String orderId,
        String status,
        String message,
        String source
) {
}
