package com.ordersystem.orderservice.servImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ordersystem.orderservice.models.Order;
import com.ordersystem.orderservice.repositories.OrderRepository;
import com.ordersystem.orderservice.services.OrderService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class OrderImpl implements OrderService {

	private final OrderRepository orderRepository;

	@Override
	public Order saveOrder(Order order) {

		return orderRepository.save(order);
	}

	@Override
	public List<Order> getAllOrders() {

		return orderRepository.findAll();
	}

	@Override
	public Optional<Order> getOderById(Long id) {

		return orderRepository.findById(id);
	}

	@Override
	public Order updateOrder(Long id, Order order) {

		Order oder = orderRepository.findById(id).orElseThrow();

		oder.setProduct(order.getProduct());
		oder.setQuantity(order.getQuantity());
		oder.setPrice(order.getPrice());

		return orderRepository.save(oder);
	}

	@Override
	public void deleteOrder(Long id) {

		Order oder = orderRepository.findById(id).orElseThrow();

		orderRepository.delete(oder);

	}

}
