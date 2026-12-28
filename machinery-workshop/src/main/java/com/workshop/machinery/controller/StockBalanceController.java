package com.workshop.machinery.controller;

import com.workshop.machinery.service.StockBalanceService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/stock-balance")
public class StockBalanceController {

    private final StockBalanceService service;

    public StockBalanceController(StockBalanceService service) {
        this.service = service;
    }

    @GetMapping("/{machineModelId}")
    public Long getCurrentStock(@PathVariable Long machineModelId) {
        return service.getCurrentStock(machineModelId);
    }
}