package com.paymentapp.payments.server.payment.service;

import com.paymentapp.payments.server.payment.controller.mapper.PaymentMapper;
import com.paymentapp.payments.server.payment.domain.Payment;
import com.paymentapp.payments.server.payment.domain.dto.PaymentRequest;
import com.paymentapp.payments.server.payment.domain.dto.PaymentResponse;
import com.paymentapp.payments.server.payment.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.UUID;

@Service
public class PaymentService {

    private final PaymentRepository repository;

    public PaymentService(PaymentRepository repository) {
        this.repository = repository;
    }

    public PaymentResponse processPayment(PaymentRequest request) {

        Payment payment = PaymentMapper.toEntity(request);
        payment = repository.save(payment);

        // simulare payment
        boolean success = Math.random() > 0.2;

        if (success) {
            payment.setStatus("SUCCESS");
            payment.setTransactionId(UUID.randomUUID().toString());
        } else {
            payment.setStatus("FAILED");
        }

        payment = repository.save(payment);

        return PaymentMapper.toResponse(payment);
    }

    public List<PaymentResponse> getAllPayments() {
        return repository.findAll()
                .stream()
                .map(PaymentMapper::toResponse)
                .toList();
    }
}
