package com.paymentapp.payments.server.payment.domain.dto;

import java.math.BigDecimal;

public record PaymentRequest(
        String orderId,
        BigDecimal amount,
        String currency
) {}
