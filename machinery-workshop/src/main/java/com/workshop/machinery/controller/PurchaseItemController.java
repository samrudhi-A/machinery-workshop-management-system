package com.workshop.machinery.controller;

import com.workshop.machinery.entity.PurchaseItem;
import com.workshop.machinery.service.PurchaseItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchase-items")
public class PurchaseItemController {

    private final PurchaseItemService service;

    public PurchaseItemController(PurchaseItemService service) {
        this.service = service;
    }

    // Add purchase item
    @PostMapping
    public PurchaseItem addPurchaseItem(@RequestBody PurchaseItem item) {
        return service.addPurchaseItem(item);
    }

    // Get all purchase items
    @GetMapping
    public List<PurchaseItem> getAllPurchaseItems() {
        return service.getAllPurchaseItems();
    }
}