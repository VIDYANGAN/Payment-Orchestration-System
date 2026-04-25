package com.yuno.PaymentOrchestrationSystem.provider.impl;

import org.springframework.stereotype.Component;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentStatus;
import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;
import com.yuno.PaymentOrchestrationSystem.payment.dto.ProviderPaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;
import com.yuno.PaymentOrchestrationSystem.provider.connector.PaymentProvider;

@Component
public class ProviderBConnector implements PaymentProvider {

    @Override
    public ProviderType getProviderType() {
        return ProviderType.PROVIDER_B;
    }

    @Override
    public ProviderPaymentResponse processPayment(PaymentEntity payment) {
        return ProviderPaymentResponse.builder()
                .success(true)
                .paymentStatus(PaymentStatus.SUCCESS)
                .providerType(ProviderType.PROVIDER_B)
                .providerReference("PB-" + payment.getPaymentReference())
                .message("Payment processed successfully by Provider B")
                .build();
    }
}