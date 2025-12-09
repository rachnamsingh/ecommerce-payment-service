package com.ecommerce.service.event;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentSuccessEvent {
    private long orderId;
    private String paymentId;
    private String paymentStatus;
}
