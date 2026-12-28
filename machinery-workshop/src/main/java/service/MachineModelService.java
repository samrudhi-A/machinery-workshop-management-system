package com.workshop.machinery.service;

import com.workshop.machinery.entity.MachineModel;
import com.workshop.machinery.repository.MachineModelRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class MachineModelService {

    private final MachineModelRepository repository;

    public MachineModelService(MachineModelRepository repository) {
        this.repository = repository;
    }

    public MachineModel addMachineModel(MachineModel machineModel) {
        return repository.save(machineModel);
    }

    public MachineModel updateMachineModel(Long id, MachineModel updatedMachine) {

        MachineModel existingMachine = repository.findById(id)
                .orElseThrow(() -> new RuntimeException("Machine model not found"));

        existingMachine.setCategory(updatedMachine.getCategory());
        existingMachine.setBrand(updatedMachine.getBrand());
        existingMachine.setModelName(updatedMachine.getModelName());
        existingMachine.setHorsepower(updatedMachine.getHorsepower());
        existingMachine.setSpecifications(updatedMachine.getSpecifications());
        existingMachine.setActive(updatedMachine.isActive());

        return repository.save(existingMachine);
    }

    public List<MachineModel> getAllMachineModels() {
        return repository.findAll();
    }

    public void deleteMachineModel(Long id) {
        repository.deleteById(id);
    }
}