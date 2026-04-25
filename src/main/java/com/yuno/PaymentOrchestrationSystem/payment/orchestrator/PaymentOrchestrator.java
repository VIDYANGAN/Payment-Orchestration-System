package com.yuno.PaymentOrchestrationSystem.payment.orchestrator;

import org.springframework.stereotype.Component;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentStatus;
import com.yuno.PaymentOrchestrationSystem.enums.ProviderType;
import com.yuno.PaymentOrchestrationSystem.payment.dto.ProviderPaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;
import com.yuno.PaymentOrchestrationSystem.payment.repository.PaymentRepository;
import com.yuno.PaymentOrchestrationSystem.provider.connector.PaymentProvider;
import com.yuno.PaymentOrchestrationSystem.routing.engine.RoutingEngine;

import java.time.LocalDateTime;
import java.util.EnumMap;
import java.util.List;
import java.util.Map;

@Component
public class PaymentOrchestrator {

    private final RoutingEngine routingEngine;
    private final PaymentRepository paymentRepository;
    private final Map<ProviderType, PaymentProvider> providerMap;

    public PaymentOrchestrator(RoutingEngine routingEngine,
                               PaymentRepository paymentRepository,
                               List<PaymentProvider> providers) {
        this.routingEngine = routingEngine;
        this.paymentRepository = paymentRepository;
        this.providerMap = new EnumMap<>(ProviderType.class);

        for (PaymentProvider provider : providers) {
            providerMap.put(provider.getProviderType(), provider);
        }
    }

    public PaymentEntity orchestrate(PaymentEntity payment) {
        payment.setPaymentStatus(PaymentStatus.PROCESSING);
        payment.setUpdatedAt(LocalDateTime.now());
        paymentRepository.save(payment);

        ProviderType selectedProvider = routingEngine.determineProvider(payment);
        PaymentProvider paymentProvider = providerMap.get(selectedProvider);

        payment.setProvider(selectedProvider);
        payment.setUpdatedAt(LocalDateTime.now());
        paymentRepository.save(payment);

        ProviderPaymentResponse providerResponse = paymentProvider.processPayment(payment);

        if (providerResponse.isSuccess()) {
            payment.setPaymentStatus(PaymentStatus.SUCCESS);
        } else {
            payment.setPaymentStatus(PaymentStatus.FAILED);
        }

        payment.setProvider(providerResponse.getProviderType());
        payment.setUpdatedAt(LocalDateTime.now());

        return paymentRepository.save(payment);
    }
}