package com.example.demo.event;

public class PaymentFailedEvent {
    private Long orderId;
    private Long productId;
    private Long quantity;
    private String reason;

    public PaymentFailedEvent() {}

    public PaymentFailedEvent(Long orderId, Long productId, long qty, String reason) {
        this.orderId = orderId;
        this.productId = productId;
        this.quantity = qty;
        this.reason = reason;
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

    public String getReason() {
        return reason;
    }
}
