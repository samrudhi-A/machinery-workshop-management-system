package com.workshop.machinery.service;

import com.workshop.machinery.entity.SaleItem;
import com.workshop.machinery.entity.Sale;
import com.workshop.machinery.entity.MachineModel;
import com.workshop.machinery.repository.SaleItemRepository;
import com.workshop.machinery.repository.SaleRepository;
import com.workshop.machinery.repository.MachineModelRepository;
import com.workshop.machinery.repository.StockBalanceRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class SaleItemService {

    private final SaleItemRepository itemRepository;
    private final SaleRepository saleRepository;
    private final MachineModelRepository machineModelRepository;
    private final StockBalanceRepository stockBalanceRepository;
    private final StockMovementService stockMovementService;

    public SaleItemService(
            SaleItemRepository itemRepository,
            SaleRepository saleRepository,
            MachineModelRepository machineModelRepository,
            StockBalanceRepository stockBalanceRepository,
            StockMovementService stockMovementService) {

        this.itemRepository = itemRepository;
        this.saleRepository = saleRepository;
        this.machineModelRepository = machineModelRepository;
        this.stockBalanceRepository = stockBalanceRepository;
        this.stockMovementService = stockMovementService;
    }

    @Transactional
    public SaleItem addSaleItem(SaleItem item) {

        if (item.getQuantity() == null || item.getQuantity() <= 0) {
            throw new RuntimeException("Quantity must be greater than zero");
        }

        if (item.getUnitSellingPrice() == null ||
                item.getUnitSellingPrice().signum() < 0) {
            throw new RuntimeException("Selling price cannot be negative");
        }

        if (item.getUnitCostAtSale() == null ||
                item.getUnitCostAtSale().signum() < 0) {
            throw new RuntimeException("Machine cost cannot be negative");
        }

        Long saleId = item.getSale().getId();
        Long machineModelId = item.getMachineModel().getId();

        Sale sale = saleRepository.findById(saleId)
                .orElseThrow(() -> new RuntimeException("Sale not found"));

        MachineModel machineModel = machineModelRepository.findById(machineModelId)
                .orElseThrow(() -> new RuntimeException("Machine model not found"));

        Long currentStock = stockBalanceRepository.getCurrentStock(machineModelId);

        if (currentStock == null || currentStock < item.getQuantity()) {
            throw new RuntimeException("Insufficient stock available");
        }

        item.setSale(sale);
        item.setMachineModel(machineModel);

        SaleItem savedItem = itemRepository.save(item);

        stockMovementService.recordMovement(
                machineModel,
                "SALE",
                -item.getQuantity(),
                "SALE",
                sale.getId(),
                "Stock reduced through sale"
        );

        return savedItem;
    }

    public List<SaleItem> getAllSaleItems() {
        return itemRepository.findAll();
    }
}