package com.example.demo.service;

import java.util.concurrent.ThreadLocalRandom;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.example.demo.event.PaymentFailedEvent;
import com.example.demo.event.PaymentSucceededEvent;

@Service
public class PaymentService {
	private final KafkaTemplate<String, Object> kafka;

	public PaymentService(KafkaTemplate<String, Object> kafka) {
		this.kafka = kafka;
	}

	// simulate payment processing; in reality you'd call external gateway
	// simulate payment processing; in reality you'd call external gateway
	public void processPaymentAsync(Long orderId, Long productId, long qty) {
		new Thread(() -> {
			try {
				Thread.sleep(1000);
			} catch (InterruptedException ignored) {
			}

			boolean ok = ThreadLocalRandom.current().nextInt(100) < 70;

			if (ok) {
				kafka.send("payment.succeeded", new PaymentSucceededEvent(orderId, productId, qty));
			} else {
				kafka.send("payment.failed", new PaymentFailedEvent(orderId, productId, qty, "Payment failed"));
			}
		}).start();
	}

}