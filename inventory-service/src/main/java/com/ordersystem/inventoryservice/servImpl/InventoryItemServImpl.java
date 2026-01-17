package com.ordersystem.inventoryservice.servImpl;

import java.util.List;
import java.util.Optional;

import org.springframework.stereotype.Service;

import com.ordersystem.inventoryservice.models.InventoryItem;
import com.ordersystem.inventoryservice.repositories.InventoryRepository;
import com.ordersystem.inventoryservice.services.InventoryService;

import lombok.RequiredArgsConstructor;

@Service
@RequiredArgsConstructor
public class InventoryItemServImpl implements InventoryService{
	
	private final InventoryRepository inRepository;
	
	@Override
	public com.ordersystem.inventoryservice.models.InventoryItem saveInventoryItem(
			com.ordersystem.inventoryservice.models.InventoryItem inventory) {

		return inRepository.save(inventory);
	}

	@Override
	public List<com.ordersystem.inventoryservice.models.InventoryItem> getAllInventoryItem() {

		return inRepository.findAll();
	}

	@Override
	public Optional<com.ordersystem.inventoryservice.models.InventoryItem> getInventoryItemById(Long id) {

		return inRepository.findById(id);
	}

	@Override
	public void deleteInventoryItem(Long id) {

		inRepository.deleteById(id);
	}

	@Override
	public InventoryItem updateInventoryItem(Long id, InventoryItem inventory) {
		
		InventoryItem inItem = inRepository.findById(id).orElseThrow();
		
		inItem.setProduct(inventory.getProduct());
		inItem.setQuantity(inventory.getQuantity());
		
		return inRepository.save(inItem);
	}
	
	
	
	
	
	
	

}
