package com.fadel.demo.service;

import com.fadel.demo.dto.ProductRequest;
import com.fadel.demo.dto.ProductResponse;
import com.fadel.demo.exception.ResourceNotFoundException;
import com.fadel.demo.mapper.ProductMapper;
import com.fadel.demo.model.Product;
import com.fadel.demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.CacheEvict;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@Transactional(readOnly = true)
public class ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;

    public List<ProductResponse> getAllProducts() {
        return productRepository.findAll()
                .stream()
                .map(productMapper::toResponse)
                .toList();
    }

    @Cacheable(value = "products", key = "#id")
    public ProductResponse getProductById(Long id) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + id));
        return productMapper.toResponse(product);
    }

    @Transactional
    @CacheEvict(value = "products", allEntries = true)
    public ProductResponse createProduct(ProductRequest request) {
        if (productRepository.existsBySku(request.sku())) {
            throw new IllegalArgumentException(
                    "Product with SKU " + request.sku() + " already exists");
        }
        Product product = productMapper.toEntity(request);
        Product saved = productRepository.save(product);
        log.info("Product created: {}", saved.getSku());
        return productMapper.toResponse(saved);
    }

    @Transactional
    @CacheEvict(value = "products", key = "#id")
    public ProductResponse updateProduct(Long id, ProductRequest request) {
        Product product = productRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Product not found with ID: " + id));
        productMapper.updateEntity(product, request);
        Product saved = productRepository.save(product);
        log.info("Product updated: {}", saved.getSku());
        return productMapper.toResponse(saved);
    }

    @Transactional
    @CacheEvict(value = "products", key = "#id")
    public void deleteProduct(Long id) {
        if (!productRepository.existsById(id)) {
            throw new ResourceNotFoundException(
                    "Product not found with ID: " + id);
        }
        productRepository.deleteById(id);
        log.info("Product deleted: {}", id);
    }
}
