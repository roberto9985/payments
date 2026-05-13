package com.paymentapp.payments.server.kafka.events;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.core.annotation.Order;

import java.math.BigDecimal;
import java.util.List;

//@Getter
//@Setter
//@NoArgsConstructor
//@AllArgsConstructor
public final class OrderPaymentEvent{

    public OrderPaymentEvent(String orderId, List<String> items) {
        this.orderId = orderId;
        this.items = items;
    }

    private final String orderId;
    private final List<String> items;

    public String getOrderId() {
        return orderId;
    }

    public List<String> getItems() {
        return items;
    }

}
