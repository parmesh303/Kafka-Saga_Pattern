package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Reservation {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long orderId;
	private Long productId;
	private long qty;
	private Instant expiresAt;

	public Reservation(Long orderId, Long productId, long qty, Instant expiresAt) {
		this.orderId = orderId;
		this.productId = productId;
		this.qty = qty;
		this.expiresAt = expiresAt;
	}
}