package com.learning.ecommerce.order_service.controller;


import com.learning.ecommerce.order_service.DTO.OrderRequestDTO;
import com.learning.ecommerce.order_service.DTO.OrderRequestItemDTO;
import com.learning.ecommerce.order_service.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping ("orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;



    @GetMapping
    public ResponseEntity<List<OrderRequestDTO>> getAllOrders(){
        return ResponseEntity.ok(orderService.getAllOrders());
    }

    @GetMapping("{id}")
    public ResponseEntity<OrderRequestDTO> getOrderById(@PathVariable Long id){
        return ResponseEntity.ok(orderService.getOrderById(id));
    }

    @PutMapping("/confirm_order")
    public ResponseEntity<OrderRequestDTO> confirmOrder(@RequestBody OrderRequestItemDTO requestOrder){

        return ResponseEntity.ok(orderService.confirmOrder(requestOrder));
    }


}
