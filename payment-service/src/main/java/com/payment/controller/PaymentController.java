package com.payment.controller;

import com.payment.dto.PaymentEvent;
import com.payment.producer.PaymentProducer;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentProducer paymentProducer;

    @PostMapping
    public String makePayment(
            @RequestBody PaymentEvent event
    ) {

        event.setStatus("SUCCESS");

        paymentProducer.sendPaymentEvent(event);

        return "Payment Event Published Successfully";
    }
}