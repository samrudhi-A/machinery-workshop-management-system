package com.workshop.machinery.repository;

import com.workshop.machinery.entity.PurchaseItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface PurchaseItemRepository
        extends JpaRepository<PurchaseItem, Long> {

}