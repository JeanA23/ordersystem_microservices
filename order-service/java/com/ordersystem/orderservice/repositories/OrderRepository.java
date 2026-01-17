package com.ordersystem.orderservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ordersystem.orderservice.models.Order;

public interface OrderRepository extends JpaRepository<Order, Long> {

}
