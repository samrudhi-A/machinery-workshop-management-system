package com.workshop.machinery.service;

import com.workshop.machinery.entity.Sale;
import com.workshop.machinery.repository.SaleRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SaleService {

    private final SaleRepository repository;

    public SaleService(SaleRepository repository) {
        this.repository = repository;
    }

    public Sale addSale(Sale sale) {
        return repository.save(sale);
    }

    public List<Sale> getAllSales() {
        return repository.findAll();
    }

    public Sale updateSale(Long id, Sale updatedSale) {

        Sale existingSale = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Sale not found"));

        existingSale.setCustomer(updatedSale.getCustomer());
        existingSale.setInvoiceNumber(updatedSale.getInvoiceNumber());
        existingSale.setSaleDate(updatedSale.getSaleDate());
        existingSale.setDiscountAmount(updatedSale.getDiscountAmount());
        existingSale.setNotes(updatedSale.getNotes());

        return repository.save(existingSale);
    }

    public void deleteSale(Long id) {
        repository.deleteById(id);
    }
}