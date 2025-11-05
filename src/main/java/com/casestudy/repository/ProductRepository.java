package com.casestudy.repository;

import com.casestudy.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.Optional;

/**
 * Spring Data JPA repository for the Product entity.
 * Provides ready-to-use CRUD operations by extending JpaRepository.
 * Spring automatically implements this interface at runtime using Hibernate.
 */
public interface ProductRepository extends JpaRepository<Product, Long> {

    /**
     * Custom query method. Spring Data JPA derives the SQL query 
     * (SELECT * FROM product WHERE sku = ?) automatically from the method name.
     */
    Optional<Product> findBySku(String sku);
    
    // Additional queries like save(), findById(), findAll() are inherited.
}