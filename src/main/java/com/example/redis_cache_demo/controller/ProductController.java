package com.example.redis_cache_demo.controller;

import com.example.redis_cache_demo.model.Product;
import com.example.redis_cache_demo.service.ProductService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/products")
@RequiredArgsConstructor
@Slf4j
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable Long id) {
        log.info("🌐 API Request geldi: Product ID = {}", id);

        long startTime = System.currentTimeMillis();

        Product product = productService.getProductById(id)
                .orElse(null);

        long endTime = System.currentTimeMillis();
        long duration = endTime - startTime;

        log.info("⏱️ Response süresi: {} ms", duration);

        if (product == null) {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.ok(product);
    }
}
