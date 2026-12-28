package com.workshop.machinery.controller;

import com.workshop.machinery.entity.Purchase;
import com.workshop.machinery.service.PurchaseService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/purchases")
public class PurchaseController {

    private final PurchaseService service;

    public PurchaseController(PurchaseService service) {
        this.service = service;
    }

    // Add purchase
    @PostMapping
    public Purchase addPurchase(@RequestBody Purchase purchase) {
        return service.addPurchase(purchase);
    }

    // Get all purchases
    @GetMapping
    public List<Purchase> getAllPurchases() {
        return service.getAllPurchases();
    }

    // Update purchase
    @PutMapping("/{id}")
    public Purchase updatePurchase(
            @PathVariable Long id,
            @RequestBody Purchase purchase) {

        return service.updatePurchase(id, purchase);
    }

    // Delete purchase
    @DeleteMapping("/{id}")
    public String deletePurchase(@PathVariable Long id) {
        service.deletePurchase(id);
        return "Purchase deleted successfully";
    }
}