package com.workshop.machinery.repository;

import com.workshop.machinery.entity.StockMovement;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StockBalanceRepository
        extends JpaRepository<StockMovement, Long> {

    @Query("""
        SELECT COALESCE(SUM(sm.quantityChange), 0)
        FROM StockMovement sm
        WHERE sm.machineModel.id = :machineModelId
    """)
    Long getCurrentStock(@Param("machineModelId") Long machineModelId);
}