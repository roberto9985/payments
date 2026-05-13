package com.paymentapp.payments.server.payment.domain.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record PaymentResponse(
        Long id,
        String orderId,
        BigDecimal amount,
        String currency,
        String status,
        String transactionId,
        LocalDateTime createdAt
) {}