package com.example.resilience4jdemo.model;

public record PaymentProviderResponse(
        String orderId,
        boolean successful,
        String providerReference,
        String source
) {
}
