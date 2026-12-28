package com.workshop.machinery.controller;

import com.workshop.machinery.entity.StockMovement;
import com.workshop.machinery.service.StockMovementService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/stock-movements")
public class StockMovementController {

    private final StockMovementService service;

    public StockMovementController(StockMovementService service) {
        this.service = service;
    }

    // Get all stock movements
    @GetMapping
    public List<StockMovement> getAllMovements() {
        return service.getAllMovements();
    }
}