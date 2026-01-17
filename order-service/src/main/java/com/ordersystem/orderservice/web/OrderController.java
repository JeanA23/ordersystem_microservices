package com.ordersystem.orderservice.web;

import java.util.List;
import java.util.Optional;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.ordersystem.orderservice.models.Order;
import com.ordersystem.orderservice.services.OrderService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/orders")
@RequiredArgsConstructor
public class OrderController {

	private final OrderService orderService;

	@GetMapping
	public List<Order> getAllOrders() {
		return orderService.getAllOrders();
	}

	@GetMapping("/{id}")
	public Optional<Order> getOrderById(@PathVariable Long id) {
		return orderService.getOderById(id);
	}

	@PostMapping("/create")
	public Order createOrder(@RequestBody Order order) {
		return orderService.saveOrder(order);
	}

	@DeleteMapping("/{id}")
	public void deleteOrder(@PathVariable Long id) {

		orderService.deleteOrder(id);
	}

	@PutMapping("/{id}")
	public Order updateProduct(@PathVariable Long id, @RequestBody Order order) {

		return orderService.updateOrder(id, order);
	}
}
