package com.yuno.PaymentOrchestrationSystem.payment.controller;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import com.yuno.PaymentOrchestrationSystem.payment.dto.CreatePaymentRequest;
import com.yuno.PaymentOrchestrationSystem.payment.dto.CreatePaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.dto.PaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.service.PaymentService;

import java.util.UUID;

@RestController
@RequestMapping("/api/v1/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(PaymentService paymentService) {
        this.paymentService = paymentService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CreatePaymentResponse createPayment(
            @Valid @RequestBody CreatePaymentRequest request) {

        return paymentService.createPayment(request);
    }

    @GetMapping("/{paymentId}")
    public PaymentResponse getPayment(@PathVariable UUID paymentId) {
        return paymentService.getPaymentById(paymentId);
    }
}