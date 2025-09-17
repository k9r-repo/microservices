package com.k9r.microservices.product_stock_service.entity;

import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductStockRepoitory extends JpaRepository<ProductStock, Long> {
    ProductStock findByProductNameAndProductAvailability(String productName, String productAvailability);
}
