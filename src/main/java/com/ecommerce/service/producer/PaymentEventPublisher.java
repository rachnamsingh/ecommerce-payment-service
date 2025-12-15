package com.ecommerce.service.producer;

import com.ecommerce.service.event.OrderCreatedEvent;
import com.ecommerce.service.event.PaymentEventFailed;
import com.ecommerce.service.event.PaymentSuccessEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaymentEventPublisher {

    private final KafkaTemplate<String, Object> kafkaTemplate;

    public void publishSuccess(PaymentSuccessEvent paymentSuccessEvent) {
        kafkaTemplate.send("payment-success", paymentSuccessEvent);
    }
    public void publishFailed(PaymentEventFailed paymentEventFailed) {
        kafkaTemplate.send("payment-failed", paymentEventFailed);
    }
}
