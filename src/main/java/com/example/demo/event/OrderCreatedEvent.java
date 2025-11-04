package com.example.demo.event;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class OrderCreatedEvent {
	private final Long orderId;
	private final Long productId;
	private final long qty;
}