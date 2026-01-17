package com.ordersystem.inventoryservice.web;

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

import com.ordersystem.inventoryservice.models.InventoryItem;
import com.ordersystem.inventoryservice.services.InventoryService;

import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/v1/inventories")
@RequiredArgsConstructor
public class InventoryController {

	private final InventoryService inService;
	
	 	@GetMapping
	    public List<InventoryItem> getAllItems() {
	        return inService.getAllInventoryItem();
	    }

	    @GetMapping("/{id}")
	    public Optional<InventoryItem> getItemById(@PathVariable Long id) {
	        return inService.getInventoryItemById(id);
	    }

	    @PostMapping("/create")
	    public InventoryItem createItem(@RequestBody InventoryItem item) {
	        return inService.saveInventoryItem(item);
	    }

	    @DeleteMapping("/{id}")
	    public void deleteItem(@PathVariable Long id) {
	        inService.deleteInventoryItem(id);
	    }
	    
	    @PutMapping("/{id}")
	    public InventoryItem updateInventoryItem(@PathVariable Long id, @RequestBody InventoryItem item) {
	    	
	    	return inService.updateInventoryItem(id, item);
	    }
	    
	    @GetMapping("/ok")
	    public String testok() {
	    	
	    	return "ok";
	    }
}
