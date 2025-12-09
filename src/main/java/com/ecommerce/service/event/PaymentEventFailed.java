package com.ecommerce.service.event;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class PaymentEventFailed {
    private Long orderId;
    private String reason;
    private String paymentStatus;
}
