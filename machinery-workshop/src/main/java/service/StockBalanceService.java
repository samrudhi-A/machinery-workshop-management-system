package com.workshop.machinery.service;

import com.workshop.machinery.repository.StockBalanceRepository;
import org.springframework.stereotype.Service;

@Service
public class StockBalanceService {

    private final StockBalanceRepository repository;

    public StockBalanceService(StockBalanceRepository repository) {
        this.repository = repository;
    }

    public Long getCurrentStock(Long machineModelId) {
        return repository.getCurrentStock(machineModelId);
    }
}