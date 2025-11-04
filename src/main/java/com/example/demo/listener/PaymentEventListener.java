package com.example.demo.listener;

import com.example.demo.event.PaymentSucceededEvent;
import com.example.demo.event.PaymentFailedEvent;
import com.example.demo.service.OrderService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class PaymentEventListener {
    private final OrderService orderService;
    public PaymentEventListener(OrderService orderService){ this.orderService = orderService; }

    @KafkaListener(topics = "payment.succeeded", groupId = "payment-group")
    public void onPaymentSucceeded(PaymentSucceededEvent event){ orderService.markPaymentSucceeded(event.getOrderId()); }

    @KafkaListener(topics = "payment.failed", groupId = "payment-group")
    public void onPaymentFailed(PaymentFailedEvent event){ orderService.markPaymentFailed(event.getOrderId()); }
}