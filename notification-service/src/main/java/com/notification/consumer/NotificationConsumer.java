package com.notification.consumer;

import com.notification.dto.PaymentEvent;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.annotation.RetryableTopic;
import org.springframework.kafka.retrytopic.TopicSuffixingStrategy;
import org.springframework.stereotype.Component;
import org.springframework.retry.annotation.Backoff;

@Component
public class NotificationConsumer {

    @RetryableTopic(attempts = "3")
    @KafkaListener(
            topics = "payment-topic",
            groupId = "notification-group",
            concurrency = "3"
    )
    public void consume(PaymentEvent event) {

//        System.out.println(
//                "Notification Received : " + event
//        );
        System.out.println(
                "Thread : "
                        + Thread.currentThread().getName()
                        + " Received : "
                        + event
        );
    }
}