package com.ecommerce.service.consumer;

import com.ecommerce.service.event.OrderCreatedEvent;
import com.ecommerce.service.serviceImpl.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderCreatedListener {
    private final PaymentService paymentService;

    @KafkaListener(topics = "order-created", groupId = "ecommerce-payment-service")
    public void listen(OrderCreatedEvent event){
        System.out.println("OrderCreatedListener received "+event);
        paymentService.processPayment(event);
    }
}