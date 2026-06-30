package com.example.resilience4jdemo.client;

import com.example.resilience4jdemo.model.PaymentProviderResponse;
import org.springframework.stereotype.Component;

import java.util.UUID;

@Component
public class PaymentProviderClient {

    public PaymentProviderResponse charge(String orderId, boolean fail) {
        if (fail) {
            throw new IllegalStateException("Payment provider is temporarily unavailable");
        }

        return new PaymentProviderResponse(
                orderId,
                true,
                UUID.randomUUID().toString(),
                "payment-provider"
        );
    }
}
