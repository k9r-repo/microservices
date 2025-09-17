package com.k9r.microservices.product_stock_service.controller;

import com.k9r.microservices.product_stock_service.beans.ProductStockBean;
import com.k9r.microservices.product_stock_service.entity.ProductStock;
import com.k9r.microservices.product_stock_service.entity.ProductStockRepoitory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class ProductStoclkController {

    @Autowired
    Environment environment;
    @Autowired
    ProductStockRepoitory repoitory;

    @GetMapping("/check-product-stock/productName/{productName}/productAvailability/{productAvailability}")
    public ProductStockBean checkProductStock(@PathVariable String productName,
                                              @PathVariable String productAvailability) {
        ProductStock productStock = repoitory.findByProductNameAndProductAvailability(productName, productAvailability);
        ProductStockBean productStockBean = new ProductStockBean(
                productStock.getId(),
                productStock.getProductName(),
                productStock.getProductPrice(),
                productStock.getProductAvailability(),
                productStock.getDiscountOffer(),
                Integer.parseInt(environment.getProperty("local.server.port"))
        );
        return productStockBean;
    }
}
