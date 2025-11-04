package com.example.demo.event;

public class PaymentSucceededEvent {
    private Long orderId;
    private Long productId;
    private Long quantity;

    public PaymentSucceededEvent() {}

    public PaymentSucceededEvent(Long orderId, Long productId, long qty) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = qty;
    }

    public Long getOrderId() {
        return orderId;
    }

    public Long getProductId() {
        return productId;
    }

    public Long getQuantity() {
        return quantity;
    }
}
