package com.ordersystem.inventoryservice.repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.ordersystem.inventoryservice.models.InventoryItem;

public interface InventoryRepository extends JpaRepository<InventoryItem, Long>{

}
