package com.workshop.machinery.controller;

import com.workshop.machinery.entity.MachineCategory;
import com.workshop.machinery.service.MachineCategoryService;

import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/categories")
public class MachineCategoryController {

    private final MachineCategoryService service;

    public MachineCategoryController(MachineCategoryService service) {
        this.service = service;
    }

    // Add a new category
    @PostMapping
    public MachineCategory addCategory(
            @RequestBody MachineCategory category) {

        return service.addCategory(category);
    }

    // Get all categories
    @GetMapping
    public List<MachineCategory> getAllCategories() {

        return service.getAllCategories();
    }

    // Delete a category
    @DeleteMapping("/{id}")
    public String deleteCategory(@PathVariable Long id) {

        service.deleteCategory(id);
        return "Category deleted successfully";
    }
}