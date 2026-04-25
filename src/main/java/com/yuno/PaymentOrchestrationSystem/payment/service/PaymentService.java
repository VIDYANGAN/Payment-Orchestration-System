package com.yuno.PaymentOrchestrationSystem.payment.service;

import java.util.UUID;

import com.yuno.PaymentOrchestrationSystem.payment.dto.CreatePaymentRequest;
import com.yuno.PaymentOrchestrationSystem.payment.dto.CreatePaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.dto.PaymentResponse;

public interface PaymentService {

    CreatePaymentResponse createPayment(CreatePaymentRequest request);

    PaymentResponse getPaymentById(UUID paymentId);
}