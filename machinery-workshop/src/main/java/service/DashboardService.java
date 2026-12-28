package com.workshop.machinery.service;

import com.workshop.machinery.entity.*;
import com.workshop.machinery.repository.*;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final SaleItemRepository saleItemRepository;
    private final PaymentRepository paymentRepository;
    private final ExpenseRepository expenseRepository;
    private final PurchaseItemRepository purchaseItemRepository;

    public DashboardService(
            SaleItemRepository saleItemRepository,
            PaymentRepository paymentRepository,
            ExpenseRepository expenseRepository,
            PurchaseItemRepository purchaseItemRepository) {

        this.saleItemRepository = saleItemRepository;
        this.paymentRepository = paymentRepository;
        this.expenseRepository = expenseRepository;
        this.purchaseItemRepository = purchaseItemRepository;
    }

    public Map<String, BigDecimal> getDashboardSummary() {

        BigDecimal totalSales = BigDecimal.ZERO;
        BigDecimal grossProfit = BigDecimal.ZERO;
        BigDecimal totalPayments = BigDecimal.ZERO;
        BigDecimal totalExpenses = BigDecimal.ZERO;
        BigDecimal totalPurchases = BigDecimal.ZERO;

        List<SaleItem> saleItems = saleItemRepository.findAll();

        for (SaleItem item : saleItems) {

            BigDecimal quantity = BigDecimal.valueOf(item.getQuantity());

            BigDecimal sellingTotal =
                    item.getUnitSellingPrice().multiply(quantity);

            BigDecimal costTotal =
                    item.getUnitCostAtSale().multiply(quantity);

            totalSales = totalSales.add(sellingTotal);

            grossProfit = grossProfit.add(
                    sellingTotal.subtract(costTotal)
            );
        }

        // Subtract sale discounts
        Map<Long, Sale> sales = new HashMap<>();

        for (SaleItem item : saleItems) {
            sales.put(item.getSale().getId(), item.getSale());
        }

        for (Sale sale : sales.values()) {
            BigDecimal discount = sale.getDiscountAmount() == null
                    ? BigDecimal.ZERO
                    : sale.getDiscountAmount();

            totalSales = totalSales.subtract(discount);
            grossProfit = grossProfit.subtract(discount);
        }

        for (Payment payment : paymentRepository.findAll()) {
            totalPayments = totalPayments.add(payment.getAmount());
        }

        for (Expense expense : expenseRepository.findAll()) {
            totalExpenses = totalExpenses.add(expense.getAmount());
        }

        for (PurchaseItem item : purchaseItemRepository.findAll()) {

            BigDecimal quantity = BigDecimal.valueOf(item.getQuantity());

            totalPurchases = totalPurchases.add(
                    item.getUnitPurchasePrice().multiply(quantity)
            );
        }

        Map<String, BigDecimal> summary = new HashMap<>();

        summary.put("totalSales", totalSales);
        summary.put("totalPurchases", totalPurchases);
        summary.put("totalPaymentsReceived", totalPayments);
        summary.put("pendingPayments", totalSales.subtract(totalPayments));
        summary.put("totalExpenses", totalExpenses);
        summary.put("grossProfit", grossProfit);
        summary.put("netProfitAfterExpenses",
                grossProfit.subtract(totalExpenses));

        return summary;
    }
}