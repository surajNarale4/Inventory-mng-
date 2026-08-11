package com.learning.ecommerce.order_service.client;


import com.learning.ecommerce.order_service.DTO.ProductDTO;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@FeignClient(name="inventory-service" , path="products")
public interface ProductClient {
    @GetMapping("/{id}")
    public ProductDTO getProduct(@PathVariable Long id);
}
