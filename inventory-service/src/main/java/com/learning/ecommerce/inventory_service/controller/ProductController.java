package com.learning.ecommerce.inventory_service.controller;

import com.learning.ecommerce.inventory_service.client.OrderClient;
import com.learning.ecommerce.inventory_service.dto.ProductDTO;
import com.learning.ecommerce.inventory_service.service.ProductService;

import lombok.AllArgsConstructor;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cloud.client.ServiceInstance;
import org.springframework.cloud.client.discovery.DiscoveryClient;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestClient;

import java.util.List;

@RequestMapping("products")
@RestController
@Slf4j
@RequiredArgsConstructor
public class ProductController {
    private final ProductService productService;
//    private final RestClient restClient;
//    private final DiscoveryClient discoveryCLient;

    private final OrderClient orderClient;

    @GetMapping("/fetchHello")
    public String sayHello(){
//        ServiceInstance orderService= discoveryCLient.getInstances("order-service").stream().findFirst().orElseThrow();
//        log.info("order service found {}",orderService);
//        log.info("uri is {}",orderService.getUri());
//        return restClient
//                        .get()
//                        .uri(orderService.getUri()+"/hello")
//                        .retrieve()
//                        .body(String.class);

        return orderClient.halloFromOrderClient();
    }

    @GetMapping
    public ResponseEntity<List<ProductDTO>> getAllProducts(){
        return ResponseEntity.ok(productService.getAllProducts());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductDTO> getProductById(@PathVariable Long id ){
        return ResponseEntity.ok(productService.getProductById(id));
    }

    @PostMapping
    public ResponseEntity<ProductDTO> saveProduct(@RequestBody ProductDTO product){
        return ResponseEntity.ok(productService.saveProduct(product));
    }

    @GetMapping("/health")
    public String health(){
        return "Healthy";
    }
}
