package com.example.demo.entity;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Product {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	private String name;
	private long availableQty;
	private long reservedQty;
	@Version
	private long version;

	public Product(String name, long qty) {
		this.name = name;
		this.availableQty = qty;
	}
}