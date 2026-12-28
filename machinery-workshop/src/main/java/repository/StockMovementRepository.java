package com.workshop.machinery.repository;

import com.workshop.machinery.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StockMovementRepository
        extends JpaRepository<StockMovement, Long> {

}