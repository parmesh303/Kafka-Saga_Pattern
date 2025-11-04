package com.example.demo.controller;

import com.example.demo.dto.CreateOrderRequest;
import com.example.demo.entity.OrderEntity;
import com.example.demo.entity.Product;
import com.example.demo.repository.ProductRepository;
import com.example.demo.repository.OrderRepository;
import com.example.demo.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api")
public class ApiController {
	private final ProductRepository products;
	private final OrderRepository orders;
	private final OrderService orderService;

	public ApiController(ProductRepository products, OrderRepository orders, OrderService orderService) {
		this.products = products;
		this.orders = orders;
		this.orderService = orderService;
	}

	@GetMapping("/products")
	public List<Product> listProducts() {
		return products.findAll();
	}

	@PostMapping("/products")
	public Product createProduct(@RequestBody Product p) {
		return products.save(p);
	}

	@PostMapping("/orders")
	public ResponseEntity<?> createOrder(@RequestBody CreateOrderRequest req) {
		try {
			OrderEntity o = orderService.placeOrder(req.getProductId(), req.getQty());
			return ResponseEntity.ok(o);
		} catch (Exception ex) {
			return ResponseEntity.badRequest().body(ex.getMessage());
		}
	}

	@GetMapping("/orders/{id}")
	public ResponseEntity<?> getOrder(@PathVariable Long id) {
		return orders.findById(id).map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());
	}
}