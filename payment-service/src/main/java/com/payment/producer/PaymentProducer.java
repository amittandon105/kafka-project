package com.payment.producer;

import com.payment.dto.PaymentEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentProducer {

    private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

    public void sendPaymentEvent(PaymentEvent event) {

        kafkaTemplate.send(
                "payment-topic",
                event.getTransactionId(),
                event
        );

        System.out.println("Payment Event Sent : " + event);
    }
}