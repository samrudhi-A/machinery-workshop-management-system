package com.workshop.machinery.service;

import com.workshop.machinery.entity.MachineCategory;
import com.workshop.machinery.repository.MachineCategoryRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MachineCategoryService {

    private final MachineCategoryRepository repository;

    public MachineCategoryService(MachineCategoryRepository repository) {
        this.repository = repository;
    }

    // Add a new category
    public MachineCategory addCategory(MachineCategory category) {
        return repository.save(category);
    }

    // Get all categories
    public List<MachineCategory> getAllCategories() {
        return repository.findAll();
    }

    // Delete a category
    public void deleteCategory(Long id) {
        repository.deleteById(id);
    }
}