package com.example.redis_cache_demo.repository;


import com.example.redis_cache_demo.model.Product;
import org.springframework.stereotype.Repository;

import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

@Repository
public class ProductRepository {

    // Fake Database (Normalde gerçek DB olurdu)
    private final Map<Long, Product> database = new HashMap<>();

    public ProductRepository() {
        // Başlangıç verileri
        database.put(1L, new Product(1L, "Laptop", 15000.0, "Electronics"));
        database.put(2L, new Product(2L, "Phone", 8000.0, "Electronics"));
        database.put(3L, new Product(3L, "Book", 50.0, "Education"));
        database.put(4L, new Product(4L, "Chair", 500.0, "Furniture"));
        database.put(5L, new Product(5L, "Desk", 1200.0, "Furniture"));
    }

    public Optional<Product> findById(Long id) {
        // DB'den okuma simülasyonu (yavaş olsun diye sleep ekledik)
        simulateSlowDatabase();
        return Optional.ofNullable(database.get(id));
    }

    private void simulateSlowDatabase() {
        try {
            System.out.println("⏳ Fake DB'den veri okunuyor... (2 saniye bekleniyor)");
            Thread.sleep(2000); // 2 saniye bekle
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}