package com.example.resilience4jdemo.service;

import com.example.resilience4jdemo.client.PaymentProviderClient;
import com.example.resilience4jdemo.model.PaymentProviderResponse;
import com.example.resilience4jdemo.model.PaymentResponse;
import io.github.resilience4j.circuitbreaker.annotation.CircuitBreaker;
import org.springframework.stereotype.Service;

@Service
public class PaymentService {

    private final PaymentProviderClient paymentProviderClient;

    public PaymentService(PaymentProviderClient paymentProviderClient) {
        this.paymentProviderClient = paymentProviderClient;
    }

    @CircuitBreaker(name = "paymentProvider", fallbackMethod = "fallbackPayment")
    public PaymentResponse processPayment(String orderId, boolean failPaymentProvider) {
        PaymentProviderResponse providerResponse =
                paymentProviderClient.charge(orderId, failPaymentProvider);

        return new PaymentResponse(
                orderId,
                "PAID",
                "Payment completed with reference: " + providerResponse.providerReference(),
                providerResponse.source()
        );
    }

    private PaymentResponse fallbackPayment(
            String orderId,
            boolean failPaymentProvider,
            Throwable throwable
    ) {
        return new PaymentResponse(
                orderId,
                "PENDING_PAYMENT",
                "Payment provider is unavailable. The order will be retried later.",
                "fallback: " + throwable.getClass().getSimpleName()
        );
    }
}
