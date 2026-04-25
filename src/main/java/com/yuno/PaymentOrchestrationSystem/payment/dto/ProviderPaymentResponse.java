package com.yuno.PaymentOrchestrationSystem.payment.dto;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentStatus;
import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ProviderPaymentResponse {

    private boolean success;
    private PaymentStatus paymentStatus;
    private ProviderType providerType;
    private String providerReference;
    private String message;
}