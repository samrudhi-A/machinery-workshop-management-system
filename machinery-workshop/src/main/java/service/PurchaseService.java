package com.workshop.machinery.service;

import com.workshop.machinery.entity.Purchase;
import com.workshop.machinery.repository.PurchaseRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PurchaseService {

    private final PurchaseRepository repository;

    public PurchaseService(PurchaseRepository repository) {
        this.repository = repository;
    }

    // Add purchase
    public Purchase addPurchase(Purchase purchase) {
        return repository.save(purchase);
    }

    // Get all purchases
    public List<Purchase> getAllPurchases() {
        return repository.findAll();
    }

    // Update purchase
    public Purchase updatePurchase(Long id, Purchase updatedPurchase) {

        Purchase existingPurchase = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Purchase not found"));

        existingPurchase.setSupplier(updatedPurchase.getSupplier());
        existingPurchase.setInvoiceNumber(updatedPurchase.getInvoiceNumber());
        existingPurchase.setPurchaseDate(updatedPurchase.getPurchaseDate());
        existingPurchase.setNotes(updatedPurchase.getNotes());

        return repository.save(existingPurchase);
    }

    // Delete purchase
    public void deletePurchase(Long id) {
        repository.deleteById(id);
    }
}