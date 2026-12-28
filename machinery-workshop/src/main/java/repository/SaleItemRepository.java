package com.workshop.machinery.repository;

import com.workshop.machinery.entity.SaleItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SaleItemRepository
        extends JpaRepository<SaleItem, Long> {

}