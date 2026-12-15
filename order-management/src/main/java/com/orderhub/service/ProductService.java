package com.orderhub.service;

import com.orderhub.dto.ProductRequest;
import com.orderhub.dto.ProductResponse;
import com.orderhub.entity.Product;
import com.orderhub.exception.ProductNotFoundException;
import com.orderhub.mapper.ProductMapper;
import com.orderhub.repository.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    // Constructor dependency injection
    public ProductService(ProductRepository productRepository,
                          ProductMapper productMapper) {

        this.productRepository = productRepository;
        this.productMapper = productMapper;
    }

    // CREATE a product
    @Transactional
    public ProductResponse createProduct(ProductRequest request) {

        Product product = productMapper.toEntity(request);

        Product savedProduct = productRepository.save(product);

        return productMapper.toResponse(savedProduct);
    }

    // READ all products
    public List<ProductResponse> getAllProducts() {

        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    // READ a single product
    public ProductResponse getProductById(Long id) {

        Product product = findProduct(id);

        return productMapper.toResponse(product);
    }

    // UPDATE an existing product
    @Transactional
    public ProductResponse updateProduct(Long id,
                                         ProductRequest request) {

        Product product = findProduct(id);

        product.update(
                request.name(),
                request.price(),
                request.quantity()
        );

        // Hibernate automatically detects entity changes
        return productMapper.toResponse(product);
    }

    // DELETE a product
    @Transactional
    public void deleteProduct(Long id) {

        Product product = findProduct(id);

        productRepository.delete(product);
    }

    // Common method to find a product
    private Product findProduct(Long id) {

        return productRepository.findById(id)
                .orElseThrow(() ->
                        new ProductNotFoundException(id));
    }
}