package com.yuno.PaymentOrchestrationSystem.payment.mapper;

import com.yuno.PaymentOrchestrationSystem.payment.dto.CreatePaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.dto.PaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;

public class PaymentMapper {

    private PaymentMapper() {
        // Prevent instantiation
    }

    // ⭐ Entity → CreatePaymentResponse
    public static CreatePaymentResponse toCreatePaymentResponse(PaymentEntity payment) {
        return CreatePaymentResponse.builder()
                .paymentId(payment.getId())
                .paymentReference(payment.getPaymentReference())
                .merchantId(payment.getMerchantId())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .paymentType(payment.getPaymentType())
                .paymentStatus(payment.getPaymentStatus())
                .provider(payment.getProvider())
                .createdAt(payment.getCreatedAt())
                .build();
    }

    // ⭐ Entity → PaymentResponse (Fetch API)
    public static PaymentResponse toPaymentResponse(PaymentEntity payment) {
        return PaymentResponse.builder()
                .paymentId(payment.getId())
                .paymentReference(payment.getPaymentReference())
                .merchantId(payment.getMerchantId())
                .amount(payment.getAmount())
                .currency(payment.getCurrency())
                .paymentType(payment.getPaymentType())
                .paymentStatus(payment.getPaymentStatus())
                .provider(payment.getProvider())
                .retryCount(payment.getRetryCount())
                .createdAt(payment.getCreatedAt())
                .updatedAt(payment.getUpdatedAt())
                .build();
    }
}