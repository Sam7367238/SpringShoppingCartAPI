package com.playground.springshoppingcartapi.service;

import com.playground.springshoppingcartapi.domain.entity.Product;
import com.playground.springshoppingcartapi.domain.mapper.ProductMapper;
import com.playground.springshoppingcartapi.domain.request.CreateProductRequest;
import com.playground.springshoppingcartapi.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductService {
    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<Product> getProducts() {
        return productRepository.findAll();
    }

    public Page<Product> getProducts(Pageable pageable) {
        return productRepository.findAll(pageable);
    }

    public Product createProduct(CreateProductRequest request) {
        Product product = productMapper.toEntity(request);

        return productRepository.save(product);
    }
}
