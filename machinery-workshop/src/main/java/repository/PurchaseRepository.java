package com.workshop.machinery.repository;

import com.workshop.machinery.entity.Purchase;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseRepository
        extends JpaRepository<Purchase, Long> {

}