package com.example.resilience4jdemo.controller;

import com.example.resilience4jdemo.model.PaymentResponse;
import com.example.resilience4jdemo.service.PaymentService;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/orders")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping("/{orderId}/payment")
    public PaymentResponse processPayment(
            @PathVariable String orderId,
            @RequestParam(defaultValue = "false") boolean failPaymentProvider
    ) {
        return paymentService.processPayment(orderId, failPaymentProvider);
    }
}
