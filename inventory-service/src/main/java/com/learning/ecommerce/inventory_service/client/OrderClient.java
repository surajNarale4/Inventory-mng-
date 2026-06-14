package com.learning.ecommerce.inventory_service.client;


import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.context.annotation.Configuration;
import org.springframework.web.bind.annotation.GetMapping;


@FeignClient(name="order-service" , path="/orders")
public interface OrderClient {

    @GetMapping("/hello")
    String halloFromOrderClient();

}
