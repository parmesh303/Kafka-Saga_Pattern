package com.example.demo.service;

import com.example.demo.entity.Product;
import com.example.demo.entity.Reservation;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.ReservationRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import java.time.Instant;
import java.util.List;
import java.util.Optional;

@Service
public class InventoryService {
	private final ProductRepository products;
	private final ReservationRepository reservations;

	public InventoryService(ProductRepository products, ReservationRepository reservations) {
		this.products = products;
		this.reservations = reservations;
	}

	@Transactional
	public Reservation reserve(Long orderId, Long productId, long qty, int ttlSeconds) {
		Product p = products.findById(productId).orElseThrow(() -> new RuntimeException("Product not found"));
		if (p.getAvailableQty() - p.getReservedQty() < qty)
			throw new RuntimeException("Insufficient stock");
		p.setReservedQty(p.getReservedQty() + qty);
		products.save(p);
		Reservation r = new Reservation(orderId, productId, qty, Instant.now().plusSeconds(ttlSeconds));
		return reservations.save(r);
	}

	@Transactional
	public void releaseReservation(Reservation r) {
		Product p = products.findById(r.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
		p.setReservedQty(Math.max(0, p.getReservedQty() - r.getQty()));
		products.save(p);
		reservations.delete(r);
	}

	@Transactional
	public void commitReservation(Reservation r) {
		Product p = products.findById(r.getProductId()).orElseThrow(() -> new RuntimeException("Product not found"));
		p.setReservedQty(Math.max(0, p.getReservedQty() - r.getQty()));
		p.setAvailableQty(Math.max(0, p.getAvailableQty() - r.getQty()));
		products.save(p);
		reservations.delete(r);
	}

	public List<Reservation> findExpired(Instant when) {
		return reservations.findByExpiresAtBefore(when);
	}
}