package com.learning.ecommerce.order_service.service;


import com.learning.ecommerce.order_service.DTO.OrderRequestDTO;
import com.learning.ecommerce.order_service.DTO.OrderRequestItemDTO;
import com.learning.ecommerce.order_service.DTO.ProductDTO;
import com.learning.ecommerce.order_service.client.ProductClient;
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
    private final ProductClient productClient;
    public List<OrderRequestDTO> getAllOrders(){
        List<Orders> orders=orderRepository.findAll();
        return orders.stream().map(o->modelMapper.map(orders,OrderRequestDTO.class)).toList();
    }

    public OrderRequestDTO getOrderById(Long id){
        return modelMapper.map(orderRepository.findById(id).orElseThrow(()->new RuntimeException()),OrderRequestDTO.class);
    }


    public OrderRequestDTO confirmOrder(OrderRequestItemDTO requestOrder) {
        //we need reduce the product count , need to call product servic here
        ProductDTO productDTO=productClient.getProduct(requestOrder.getProductId());
        return new OrderRequestDTO();
    }
}
