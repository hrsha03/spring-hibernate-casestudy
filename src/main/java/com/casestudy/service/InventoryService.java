package com.casestudy.service;

import com.casestudy.model.Product;
import com.casestudy.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.extern.slf4j.Slf4j; // Logger for output
import org.springframework.beans.factory.annotation.Autowired;

/**
 * Service layer containing the critical business logic and transaction boundary.
 * Spring automatically manages transactions due to the @Transactional annotation.
 */
@Service
@Slf4j
public class InventoryService {
    private final ProductRepository productRepository;

    // Dependency Injection: Spring injects the Repository implementation
    @Autowired
    public InventoryService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    /**
     * Executes the critical, multi-step transaction: decrement stock and log sale (simulated).
     * @Transactional ensures Atomicity. If any runtime exception occurs, 
     * the transaction will be rolled back, maintaining data integrity.
     */
    @Transactional
    public Product processSale(String sku, int quantitySold, boolean induceFailure) {
        try {
            // 1. Fetch Product (Hibernate loads entity into persistent context/session)
            Product product = productRepository.findBySku(sku)
                    .orElseThrow(() -> new RuntimeException("Product not found with SKU: " + sku));

            log.info("Current stock for {}: {}", product.getName(), product.getStockQuantity());
            
            // 2. Apply Business Logic & Mutate State
            product.decrementStock(quantitySold);

            // 3. Save Changes (Hibernate detects the state change)
            Product updatedProduct = productRepository.save(product);

            // 4. Critical step: Simulate logging the sale to a separate table
            // In a real system, another DAO call would happen here.
            if (induceFailure) {
                // If we simulate a failure AFTER stock deduction but BEFORE transaction commit, 
                // Spring must rollback the stock change.
                log.warn("--- SIMULATING TRANSACTION FAILURE (Stock change should rollback) ---");
                throw new RuntimeException("Simulated Transaction Log Failure");
            }
            
            log.info("Stock updated successfully. New Stock: {}", updatedProduct.getStockQuantity());
            // If the method reaches here, Spring commits the transaction.
            return updatedProduct;
        } catch (Exception e) {
            log.error("Transaction failed: {}", e.getMessage());
            // Spring automatically handles the rollback here because it catches the runtime exception.
            throw e; // Re-throw the exception to signal failure
        }
    }
}