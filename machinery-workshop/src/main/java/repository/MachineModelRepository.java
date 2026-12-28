package com.workshop.machinery.repository;

import com.workshop.machinery.entity.MachineModel;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MachineModelRepository
        extends JpaRepository<MachineModel, Long> {

}