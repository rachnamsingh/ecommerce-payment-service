package com.ecommerce.service.serviceImpl;

import com.ecommerce.service.event.OrderCreatedEvent;
import com.ecommerce.service.event.PaymentEventFailed;
import com.ecommerce.service.event.PaymentSuccessEvent;
import com.ecommerce.service.producer.PaymentEventPublisher;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.Random;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentEventPublisher publisher;
    private final Random random = new Random();

    public void processPayment(OrderCreatedEvent order) {
        boolean success = random.nextBoolean(); // Dummy random logic

        if(success) {
            PaymentSuccessEvent paymentSuccess = new PaymentSuccessEvent(order.getOrderId(),"PAY-"+ UUID.randomUUID(),"SUCCESS");
            publisher.publishSuccess(paymentSuccess);
        }else{
            PaymentEventFailed paymentFailed = new PaymentEventFailed(order.getOrderId(),"CARD DECLINED","FAILED");
            publisher.publishFailed(paymentFailed);
        }
    }
}
