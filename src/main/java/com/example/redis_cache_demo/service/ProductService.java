package com.example.redis_cache_demo.service;

import com.example.redis_cache_demo.model.Product;
import com.example.redis_cache_demo.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
@RequiredArgsConstructor
@Slf4j
public class ProductService {

    private final ProductRepository productRepository;

    @Cacheable(value = "products", key = "#id", unless = "#result == null")
    public Optional<Product> getProductById(Long id) {
        log.info("🔍 Service: Cache'de YOK! DB'ye gidiyoruz... ID: {}", id);
        return productRepository.findById(id);
    }
}
