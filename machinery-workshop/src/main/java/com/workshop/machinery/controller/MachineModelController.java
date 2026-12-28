package com.workshop.machinery.controller;

import com.workshop.machinery.entity.MachineModel;
import com.workshop.machinery.service.MachineModelService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/machines")
public class MachineModelController {

    private final MachineModelService service;

    public MachineModelController(MachineModelService service) {
        this.service = service;
    }

    @PostMapping
    public MachineModel addMachineModel(@RequestBody MachineModel machineModel) {
        return service.addMachineModel(machineModel);
    }

    @GetMapping
    public List<MachineModel> getAllMachineModels() {
        return service.getAllMachineModels();
    }

    @PutMapping("/{id}")
    public MachineModel updateMachineModel(
            @PathVariable Long id,
            @RequestBody MachineModel machineModel) {

        return service.updateMachineModel(id, machineModel);
    }

    @DeleteMapping("/{id}")
    public String deleteMachineModel(@PathVariable Long id) {
        service.deleteMachineModel(id);
        return "Machine model deleted successfully";
    }
}