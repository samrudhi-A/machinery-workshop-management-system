package com.workshop.machinery.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.time.LocalDateTime;

@Entity
@Table(name = "sale_items")
public class SaleItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "sale_id", nullable = false)
    private Sale sale;

    @ManyToOne
    @JoinColumn(name = "machine_model_id", nullable = false)
    private MachineModel machineModel;

    @Column(nullable = false)
    private Integer quantity;

    @Column(name = "unit_selling_price", nullable = false)
    private BigDecimal unitSellingPrice;

    @Column(name = "unit_cost_at_sale", nullable = false)
    private BigDecimal unitCostAtSale;

    @Column(name = "created_at", insertable = false, updatable = false)
    private LocalDateTime createdAt;

    public SaleItem() {
    }

    public Long getId() {
        return id;
    }

    public Sale getSale() {
        return sale;
    }

    public void setSale(Sale sale) {
        this.sale = sale;
    }

    public MachineModel getMachineModel() {
        return machineModel;
    }

    public void setMachineModel(MachineModel machineModel) {
        this.machineModel = machineModel;
    }

    public Integer getQuantity() {
        return quantity;
    }

    public void setQuantity(Integer quantity) {
        this.quantity = quantity;
    }

    public BigDecimal getUnitSellingPrice() {
        return unitSellingPrice;
    }

    public void setUnitSellingPrice(BigDecimal unitSellingPrice) {
        this.unitSellingPrice = unitSellingPrice;
    }

    public BigDecimal getUnitCostAtSale() {
        return unitCostAtSale;
    }

    public void setUnitCostAtSale(BigDecimal unitCostAtSale) {
        this.unitCostAtSale = unitCostAtSale;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }
}