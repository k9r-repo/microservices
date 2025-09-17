package com.k9r.microservices.product_enquiry_service.controller;

import com.k9r.microservices.product_enquiry_service.beans.ProductEnquiryBean;
import com.k9r.microservices.product_enquiry_service.client.ProductStockClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.math.BigDecimal;

@RestController
public class ProductEnquiryController {

    @Autowired
    ProductStockClient client;

    @GetMapping("/product-enquiry/name/{name}/availability/{availability}/unit/{unit}")
    public ProductEnquiryBean getProductEnquiry(@PathVariable String name,
                                                @PathVariable String availability,
                                                @PathVariable int unit) {
        ProductEnquiryBean productEnquiryBean = client.checkProductStock(name, availability);
        double totalPrice = productEnquiryBean.getProductPrice().doubleValue() * unit;
        double discount = productEnquiryBean.getDiscountOffer();
        double discountPrice = totalPrice - totalPrice * discount/100;
        return new ProductEnquiryBean(
                productEnquiryBean.getId(),
                name,
                productEnquiryBean.getProductPrice(),
                availability,
                productEnquiryBean.getDiscountOffer(),
                unit,
                discountPrice,
                productEnquiryBean.getPort()
        );
    }
}
