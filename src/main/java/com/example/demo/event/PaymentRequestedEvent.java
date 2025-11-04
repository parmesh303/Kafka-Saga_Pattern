package com.example.demo.event;

public class PaymentRequestedEvent {
    private Long orderId;
    private Long productId;
    private long quantity;

    public PaymentRequestedEvent() {}

    public PaymentRequestedEvent(Long orderId, Long productId, long quantity) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = quantity;
    }

    public Long getOrderId() {
        return orderId;
    }

    public Long getProductId() {
        return productId;
    }

    public long getQuantity() {
        return quantity;
    }
}
