package com.ordersystem.inventoryservice.services;

import java.util.List;
import java.util.Optional;

import com.ordersystem.inventoryservice.models.InventoryItem;

public interface InventoryService {

	InventoryItem saveInventoryItem(InventoryItem inventory);
	List<InventoryItem> getAllInventoryItem();
	Optional<InventoryItem> getInventoryItemById(Long id);
	InventoryItem updateInventoryItem(Long id, InventoryItem inventory);
	void deleteInventoryItem(Long id);
	
}
