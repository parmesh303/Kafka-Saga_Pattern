package com.example.demo.service;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.Reservation;
import com.example.demo.event.OrderCreatedEvent;
import com.example.demo.event.PaymentRequestedEvent;
import com.example.demo.repository.OrderRepository;
import com.example.demo.repository.ReservationRepository;

@Service
public class OrderService {
	private final OrderRepository orders;
	private final ReservationRepository reservations;
	private final InventoryService inventoryService;
	private final KafkaTemplate<String, Object> kafka;
	private final int ttlSeconds;

	public OrderService(OrderRepository orders, ReservationRepository reservations, InventoryService inventoryService,
			KafkaTemplate<String, Object> kafka, org.springframework.core.env.Environment env) {
		this.orders = orders;
		this.reservations = reservations;
		this.inventoryService = inventoryService;
		this.kafka = kafka;
		this.ttlSeconds = Integer.parseInt(env.getProperty("app.reservation-ttl-seconds", "60"));
	}

	@Transactional
	public OrderEntity placeOrder(Long productId, long qty) {
		OrderEntity o = new OrderEntity(productId, qty);
		orders.save(o);
		Reservation r = inventoryService.reserve(o.getId(), productId, qty, ttlSeconds);
		// publish OrderCreated to Kafka
		kafka.send("order.created", new OrderCreatedEvent(o.getId(), productId, qty));
		// Request payment
		kafka.send("payment.requested", new PaymentRequestedEvent(o.getId(), productId, qty));
		return o;
	}

	@Transactional
	public void markPaymentFailed(Long orderId) {
		OrderEntity o = orders.findById(orderId).orElseThrow();
		o.setStatus("CANCELLED");
		orders.save(o);
		reservations.findByOrderId(orderId).ifPresent(r -> inventoryService.releaseReservation(r));
	}

	@Transactional
	public void markPaymentSucceeded(Long orderId) {
		OrderEntity o = orders.findById(orderId).orElseThrow();
		o.setStatus("COMPLETED");
		orders.save(o);
		reservations.findByOrderId(orderId).ifPresent(r -> inventoryService.commitReservation(r));
	}
}