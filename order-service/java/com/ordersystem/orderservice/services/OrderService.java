package com.ordersystem.orderservice.services;

import java.util.List;
import java.util.Optional;

import com.ordersystem.orderservice.models.Order;

public interface OrderService {

	Order saveOrder(Order order);

	List<Order> getAllOrders();

	Optional<Order> getOderById(Long id);

	Order updateOrder(Long id, Order order);

	void deleteOrder(Long id);
}
