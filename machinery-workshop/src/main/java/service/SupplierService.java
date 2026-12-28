package com.workshop.machinery.service;

import com.workshop.machinery.entity.Supplier;
import com.workshop.machinery.repository.SupplierRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class SupplierService {

    private final SupplierRepository repository;

    public SupplierService(SupplierRepository repository) {
        this.repository = repository;
    }

    // Add supplier
    public Supplier addSupplier(Supplier supplier) {
        return repository.save(supplier);
    }

    // Get all suppliers
    public List<Supplier> getAllSuppliers() {
        return repository.findAll();
    }

    // Update supplier
    public Supplier updateSupplier(Long id, Supplier updatedSupplier) {

        Supplier existingSupplier = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Supplier not found"));

        existingSupplier.setSupplierName(updatedSupplier.getSupplierName());
        existingSupplier.setContactPerson(updatedSupplier.getContactPerson());
        existingSupplier.setPhone(updatedSupplier.getPhone());
        existingSupplier.setEmail(updatedSupplier.getEmail());
        existingSupplier.setAddress(updatedSupplier.getAddress());
        existingSupplier.setGstNumber(updatedSupplier.getGstNumber());

        return repository.save(existingSupplier);
    }

    // Delete supplier
    public void deleteSupplier(Long id) {
        repository.deleteById(id);
    }
}
