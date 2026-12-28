package com.workshop.machinery.repository;

import com.workshop.machinery.entity.MachineCategory;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface MachineCategoryRepository
        extends JpaRepository<MachineCategory, Long> {

}
