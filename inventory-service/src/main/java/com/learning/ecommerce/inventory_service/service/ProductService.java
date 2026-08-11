package com.learning.ecommerce.inventory_service.service;

import com.learning.ecommerce.inventory_service.dto.ProductDTO;
import com.learning.ecommerce.inventory_service.entity.Product;
import com.learning.ecommerce.inventory_service.repository.ProductRepository;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.modelmapper.ModelMapper;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.NoSuchElementException;
import java.util.Optional;

@Service
@Slf4j
@RequiredArgsConstructor
@Transactional
public class ProductService {

    private final ProductRepository productRepository;
    private final ModelMapper modelMapper;

    public List<ProductDTO> getAllProducts(){
        List<Product> products=productRepository.findAll();

        return products.stream().map(p->modelMapper.map(p, ProductDTO.class))
                .toList();
    }

    public ProductDTO getProductById(Long id){
       Product product= productRepository.findById(id).orElseThrow(()->new NoSuchElementException());
       return modelMapper.map(product, ProductDTO.class);
    }

    public ProductDTO saveProduct(ProductDTO productDTO) {
        Optional<Product> product=productRepository.findById(productDTO.getId());
        if(product.isEmpty()){
            productRepository.save(modelMapper.map(productDTO,Product.class));
        }
        Product newProduct = product.get();
        newProduct.setStock(newProduct.getStock()+productDTO.getStock());
        newProduct.setPrice(newProduct.getPrice()+productDTO.getPrice());
        return modelMapper.map(newProduct, ProductDTO.class);
    }
}

