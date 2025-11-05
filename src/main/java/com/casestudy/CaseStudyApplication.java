package com.casestudy;

import com.casestudy.model.Product;
import com.casestudy.repository.ProductRepository;
import com.casestudy.service.InventoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import lombok.extern.slf4j.Slf4j;

/**
 * Main Spring Boot application class.
 * Implements CommandLineRunner to execute logic immediately after startup.
 */
@SpringBootApplication
@Slf4j
public class CaseStudyApplication {

    @Autowired
    private ProductRepository productRepository;

	public static void main(String[] args) {
		SpringApplication.run(CaseStudyApplication.class, args);
	}

    // @Bean is used to inject this method's result into the Spring context
	@Bean
	public CommandLineRunner run(InventoryService inventoryService) {
		return args -> {
			log.info("--- SPRING BOOT & HIBERNATE INTEGRATION CASE STUDY START ---");
            
            // Initial Setup: Pre-populate the database using Hibernate
            setupInitialData(productRepository);
            
            // --- SCENARIO 1: SUCCESSFUL TRANSACTION (STOCK DECREMENTS) ---
            runSuccessfulSale(inventoryService);
            
            // --- SCENARIO 2: FAILED TRANSACTION (STOCK ROLLS BACK) ---
            runFailedSale(inventoryService);
            
            log.info("--- CASE STUDY END ---");
		};
	}
    
    // Helper method to set up initial data
    private void setupInitialData(ProductRepository productRepository) {
        Product initialProduct = new Product(null, "ADV-JAVA", "Advanced Java Book", 10);
        productRepository.save(initialProduct);
        log.info("Initial Product Saved (Hibernate INSERT): {}", initialProduct.getName());
    }

    // Runs a successful sale transaction
    private void runSuccessfulSale(InventoryService inventoryService) {
        log.info("\n=============================================");
        log.info("SCENARIO 1: Successful Transaction (Stock: 10 -> 9)");
        log.info("=============================================");
        
        try {
            inventoryService.processSale("ADV-JAVA", 1, false); // false = no induced failure
        } catch (Exception e) {
            // Should not happen
        }
        
        Product finalProduct = productRepository.findBySku("ADV-JAVA").orElse(null);
        log.info("DATABASE FINAL STATE (Success): Stock is {}", finalProduct != null ? finalProduct.getStockQuantity() : "N/A");
    }

    // Runs a failed transaction (simulating a subsequent database failure)
    private void runFailedSale(InventoryService inventoryService) {
        log.info("\n=============================================");
        log.info("SCENARIO 2: Failed Transaction (Stock: 9 -> 9 - ROLLBACK)");
        log.info("=============================================");
        
        try {
            inventoryService.processSale("ADV-JAVA", 1, true); // true = induced failure (rollback test)
        } catch (Exception e) {
            log.warn("Expected failure caught. Checking database state...");
        }

        Product finalProduct = productRepository.findBySku("ADV-JAVA").orElse(null);
        log.info("DATABASE FINAL STATE (Failure): Stock is {}", finalProduct != null ? finalProduct.getStockQuantity() : "N/A");
    }
}