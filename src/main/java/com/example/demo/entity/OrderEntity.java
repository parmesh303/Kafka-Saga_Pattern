package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import java.time.Instant;

@Entity(name = "Orders")
@Getter
@Setter
@NoArgsConstructor
public class OrderEntity {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private Long productId;
	private long qty;
	private String status; // PENDING, COMPLETED, CANCELLED
	private Instant createdAt;

	public OrderEntity(Long productId, long qty) {
		this.productId = productId;
		this.qty = qty;
		this.status = "PENDING";
		this.createdAt = Instant.now();
	}
}