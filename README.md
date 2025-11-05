# Spring Hibernate Case Study

## Overview
This repository demonstrates the integration of Spring Boot and Hibernate for building a robust Inventory Management System. It showcases key features such as:
- High-volume transaction processing.
- Declarative transaction management using Spring.
- Data persistence with Hibernate and JPA.
- In-memory database setup for quick testing (H2).

## Prerequisites
- Java 17 or higher.
- Maven 3.6+.
- An IDE like Eclipse or IntelliJ IDEA.

## Steps to Execute
1. **Clone the Repository**:
   ```bash
   git clone https://github.com/hrsha03/spring-hibernate-casestudy.git
   cd spring-hibernate-casestudy
   ```

2. **Build the Project**:
   ```bash
   mvn clean install
   ```

3. **Run the Application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Test the Functionality**:
   - Preloaded data and transaction scenarios are logged in the console.

## Key Files
- `src/main/java/com/casestudy/CaseStudyApplication.java`: Entry point of the application.
- `src/main/java/com/casestudy/service/InventoryService.java`: Core business logic.
- `src/main/java/com/casestudy/repository/ProductRepository.java`: Data access layer.
