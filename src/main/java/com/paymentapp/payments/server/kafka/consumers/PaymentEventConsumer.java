package com.paymentapp.payments.server.kafka.consumers;

import com.paymentapp.payments.server.kafka.events.OrderPaymentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventConsumer {

    @KafkaListener(topics = "payment-requests", groupId = "payment-service-group")
    public void listen(String raw) {
        System.out.println("RAW: " + raw);
    }

}