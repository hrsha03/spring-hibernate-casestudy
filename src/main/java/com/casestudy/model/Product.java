package com.casestudy.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data; // Using Lombok for boilerplate code (getters/setters/constructors)
import lombok.NoArgsConstructor;
import lombok.AllArgsConstructor;

/**
 * Represents the database entity (table) for an Inventory Product.
 * Hibernate uses this class and its annotations for ORM.
 */
@Entity 
@Data // Generates getters, setters, toString, equals, and hashCode
@NoArgsConstructor // Generates a no-argument constructor
@AllArgsConstructor // Generates a constructor with all fields
public class Product {

    @Id // Primary key
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Auto-increment
    private Long id;

    private String sku; 
    private String name;
    private int stockQuantity; // Critical field for real-time scenario

    /**
     * Business logic for reducing stock, ensuring non-negative inventory.
     * This operation will be part of the critical transaction.
     */
    public void decrementStock(int quantity) {
        if (this.stockQuantity < quantity) {
            // Throwing a runtime exception will trigger a transaction rollback by Spring
            throw new IllegalArgumentException("Insufficient stock for SKU: " + this.sku);
        }
        this.stockQuantity -= quantity;
    }
}