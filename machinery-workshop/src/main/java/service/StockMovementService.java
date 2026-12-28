package com.workshop.machinery.service;

import com.workshop.machinery.entity.MachineModel;
import com.workshop.machinery.entity.StockMovement;
import com.workshop.machinery.repository.StockMovementRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class StockMovementService {

    private final StockMovementRepository repository;

    public StockMovementService(StockMovementRepository repository) {
        this.repository = repository;
    }

    // Record a stock movement
    public StockMovement recordMovement(
            MachineModel machineModel,
            String movementType,
            Integer quantityChange,
            String referenceType,
            Long referenceId,
            String notes) {

        StockMovement movement = new StockMovement();

        movement.setMachineModel(machineModel);
        movement.setMovementType(movementType);
        movement.setQuantityChange(quantityChange);
        movement.setReferenceType(referenceType);
        movement.setReferenceId(referenceId);
        movement.setNotes(notes);
        movement.setMovementDate(LocalDateTime.now());

        return repository.save(movement);
    }

    // Get all stock movements
    public List<StockMovement> getAllMovements() {
        return repository.findAll();
    }
}