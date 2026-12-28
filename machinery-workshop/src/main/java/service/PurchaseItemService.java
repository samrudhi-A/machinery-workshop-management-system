package com.workshop.machinery.service;

import com.workshop.machinery.entity.PurchaseItem;
import com.workshop.machinery.entity.Purchase;
import com.workshop.machinery.entity.MachineModel;
import com.workshop.machinery.repository.PurchaseItemRepository;
import com.workshop.machinery.repository.PurchaseRepository;
import com.workshop.machinery.repository.MachineModelRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class PurchaseItemService {

    private final PurchaseItemRepository itemRepository;
    private final PurchaseRepository purchaseRepository;
    private final MachineModelRepository machineModelRepository;
    private final StockMovementService stockMovementService;

    public PurchaseItemService(
            PurchaseItemRepository itemRepository,
            PurchaseRepository purchaseRepository,
            MachineModelRepository machineModelRepository,
            StockMovementService stockMovementService) {

        this.itemRepository = itemRepository;
        this.purchaseRepository = purchaseRepository;
        this.machineModelRepository = machineModelRepository;
        this.stockMovementService = stockMovementService;
    }

    // Add purchase item and update stock
    @Transactional
    public PurchaseItem addPurchaseItem(PurchaseItem item) {

        if (item.getQuantity() == null || item.getQuantity() <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        if (item.getUnitPurchasePrice() == null ||
                item.getUnitPurchasePrice().signum() < 0) {
            throw new RuntimeException("Purchase price cannot be negative");
        }

        Long purchaseId = item.getPurchase().getId();
        Long machineModelId = item.getMachineModel().getId();

        Purchase purchase = purchaseRepository.findById(purchaseId)
                .orElseThrow(() -> new RuntimeException("Purchase not found"));

        MachineModel machineModel = machineModelRepository.findById(machineModelId)
                .orElseThrow(() -> new RuntimeException("Machine model not found"));

        item.setPurchase(purchase);
        item.setMachineModel(machineModel);

        PurchaseItem savedItem = itemRepository.save(item);

        stockMovementService.recordMovement(
                machineModel,
                "PURCHASE",
                item.getQuantity(),
                "PURCHASE",
                purchase.getId(),
                "Stock increased through purchase"
        );

        return savedItem;
    }

    // Get all purchase items
    public List<PurchaseItem> getAllPurchaseItems() {
        return itemRepository.findAll();
    }
}
