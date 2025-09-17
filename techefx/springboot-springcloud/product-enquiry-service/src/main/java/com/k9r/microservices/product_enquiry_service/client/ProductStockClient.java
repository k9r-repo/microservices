package com.k9r.microservices.product_enquiry_service.client;

import com.k9r.microservices.product_enquiry_service.beans.ProductEnquiryBean;
import org.springframework.cloud.loadbalancer.annotation.LoadBalancerClient;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

//@FeignClient(name = "product-stock-service", url = "localhost:8800")
@FeignClient(name = "product-stock-service")
public interface ProductStockClient {
    @GetMapping("/check-product-stock/productName/{productName}/productAvailability/{productAvailability}")
    public ProductEnquiryBean checkProductStock(@PathVariable String productName,
                                                @PathVariable String productAvailability);
}
