package com.example.demo.schedular;

import java.time.Instant;
import java.util.List;

import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import com.example.demo.entity.Reservation;
import com.example.demo.service.InventoryService;

@Component
public class ReservationCleanupScheduler {
	private final InventoryService inventoryService;

	public ReservationCleanupScheduler(InventoryService inventoryService) {
		this.inventoryService = inventoryService;
	}

	@Scheduled(fixedRate = 15000)
	public void cleanup() {
		List<Reservation> expired = inventoryService.findExpired(Instant.now());
		for (Reservation r : expired)
			inventoryService.releaseReservation(r);
	}
}