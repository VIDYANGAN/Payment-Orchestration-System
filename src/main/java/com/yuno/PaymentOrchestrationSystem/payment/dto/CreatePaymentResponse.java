package com.yuno.PaymentOrchestrationSystem.payment.dto;

import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.UUID;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentStatus;
import com.yuno.PaymentOrchestrationSystem.enums.PaymentType;
import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CreatePaymentResponse {

    private UUID paymentId;
    private String paymentReference;

    private String merchantId;
    private BigDecimal amount;
    private String currency;

    private PaymentType paymentType;
    private PaymentStatus paymentStatus;

    // ⭐ Useful for debugging + transparency
    private ProviderType provider;

    private LocalDateTime createdAt;
}