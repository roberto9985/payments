package com.paymentapp.payments.server.payment.controller.mapper;

import com.paymentapp.payments.server.payment.domain.Payment;
import com.paymentapp.payments.server.payment.domain.dto.PaymentRequest;
import com.paymentapp.payments.server.payment.domain.dto.PaymentResponse;

public class PaymentMapper {

    private PaymentMapper () {
        // Private constructor to prevent instantiation
    }

    public static Payment toEntity(PaymentRequest request) {
        Payment payment = new Payment();
        payment.setOrderId(request.orderId());
        payment.setAmount(request.amount());
        payment.setCurrency(request.currency());
        payment.setStatus("PENDING");
        return payment;
    }

    public static PaymentResponse toResponse(Payment payment) {
        return new PaymentResponse(
                payment.getId(),
                payment.getOrderId(),
                payment.getAmount(),
                payment.getCurrency(),
                payment.getStatus(),
                payment.getTransactionId(),
                payment.getCreatedAt()
        );
    }

}
