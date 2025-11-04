package com.example.demo.listener;

import com.example.demo.event.OrderCreatedEvent;
import com.example.demo.service.InventoryService;
import com.example.demo.service.PaymentService;
import com.example.demo.repository.ReservationRepository;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderEventListener {
    private final InventoryService inventoryService;
    private final PaymentService paymentService;

    public OrderEventListener(InventoryService inventoryService, PaymentService paymentService){ this.inventoryService = inventoryService; this.paymentService = paymentService; }

    @KafkaListener(topics = "order.created", groupId = "order-group")
    public void onOrderCreated(OrderCreatedEvent event){
        // In this simplified flow we already reserved during placeOrder; optionally do additional checks here
        // Trigger payment processing
        paymentService.processPaymentAsync(event.getOrderId(), event.getProductId(), event.getQty());
    }
}