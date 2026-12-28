package com.workshop.machinery.controller;

import com.workshop.machinery.entity.Sale;
import com.workshop.machinery.service.SaleService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/sales")
public class SaleController {

    private final SaleService service;

    public SaleController(SaleService service) {
        this.service = service;
    }

    @PostMapping
    public Sale addSale(@RequestBody Sale sale) {
        return service.addSale(sale);
    }

    @GetMapping
    public List<Sale> getAllSales() {
        return service.getAllSales();
    }

    @PutMapping("/{id}")
    public Sale updateSale(
            @PathVariable Long id,
            @RequestBody Sale sale) {
        return service.updateSale(id, sale);
    }

    @DeleteMapping("/{id}")
    public String deleteSale(@PathVariable Long id) {
        service.deleteSale(id);
        return "Sale deleted successfully";
    }
}