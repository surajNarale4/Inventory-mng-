package com.learning.ecommerce.order_service.service;


import com.learning.ecommerce.order_service.DTO.OrderRequestDTO;
import com.learning.ecommerce.order_service.entity.Orders;
import com.learning.ecommerce.order_service.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class OrderService {

    private final OrderRepository orderRepository;
    private final ModelMapper modelMapper;

    public List<OrderRequestDTO> getAllOrders(){
        List<Orders> orders=orderRepository.findAll();
        return orders.stream().map(o->modelMapper.map(orders,OrderRequestDTO.class)).toList();
    }

    public OrderRequestDTO getOrderById(Long id){
        return modelMapper.map(orderRepository.findById(id).orElseThrow(()->new RuntimeException()),OrderRequestDTO.class);
    }


}
