package com.yuno.PaymentOrchestrationSystem.payment.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.yuno.PaymentOrchestrationSystem.enums.PaymentStatus;
import com.yuno.PaymentOrchestrationSystem.exception.ResourceNotFoundException;
import com.yuno.PaymentOrchestrationSystem.payment.dto.CreatePaymentRequest;
import com.yuno.PaymentOrchestrationSystem.payment.dto.CreatePaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.dto.PaymentResponse;
import com.yuno.PaymentOrchestrationSystem.payment.entity.PaymentEntity;
import com.yuno.PaymentOrchestrationSystem.payment.mapper.PaymentMapper;
import com.yuno.PaymentOrchestrationSystem.payment.orchestrator.PaymentOrchestrator;
import com.yuno.PaymentOrchestrationSystem.payment.repository.PaymentRepository;

import java.time.LocalDateTime;
import java.util.Optional;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentServiceImpl implements PaymentService {

    private final PaymentRepository paymentRepository;
    private final PaymentOrchestrator paymentOrchestrator;

    @Override
    public CreatePaymentResponse createPayment(CreatePaymentRequest request) {
        Optional<PaymentEntity> existingPayment =
                paymentRepository.findByIdempotencyKey(request.getIdempotencyKey());

        if (existingPayment.isPresent()) {
            return PaymentMapper.toCreatePaymentResponse(existingPayment.get());
        }

        LocalDateTime now = LocalDateTime.now();

        PaymentEntity payment = PaymentEntity.builder()
                .paymentReference(generatePaymentReference())
                .merchantId(request.getMerchantId())
                .amount(request.getAmount())
                .currency(request.getCurrency())
                .paymentType(request.getPaymentType())
                .paymentStatus(PaymentStatus.CREATED)
                .retryCount(0)
                .idempotencyKey(request.getIdempotencyKey())
                .createdAt(now)
                .updatedAt(now)
                .build();

        PaymentEntity savedPayment = paymentRepository.save(payment);

        PaymentEntity processedPayment = paymentOrchestrator.orchestrate(savedPayment);

        return PaymentMapper.toCreatePaymentResponse(processedPayment);
    }

    @Override
    public PaymentResponse getPaymentById(UUID paymentId) {
        PaymentEntity payment = paymentRepository.findById(paymentId)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Payment not found for id: " + paymentId
                ));

        return PaymentMapper.toPaymentResponse(payment);
    }

    private String generatePaymentReference() {
        return "PAY-" + UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 12)
                .toUpperCase();
    }
}