package com.workshop.machinery.controller;

import com.workshop.machinery.entity.SaleItem;
import com.workshop.machinery.service.SaleItemService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sale-items")
public class SaleItemController {

    private final SaleItemService service;

    public SaleItemController(SaleItemService service) {
        this.service = service;
    }

    @PostMapping
    public SaleItem addSaleItem(@RequestBody SaleItem item) {
        return service.addSaleItem(item);
    }

    @GetMapping
    public List<SaleItem> getAllSaleItems() {
        return service.getAllSaleItems();
    }
}