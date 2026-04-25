package com.yuno.PaymentOrchestrationSystem.routing.strategy;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentType;
import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;
import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;

public interface RoutingStrategy {

    PaymentType getSupportedPaymentType();

    ProviderType route(PaymentEntity payment);
}