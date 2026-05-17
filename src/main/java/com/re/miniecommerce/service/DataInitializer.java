package com.re.miniecommerce.service;

import com.re.miniecommerce.entity.Category;
import com.re.miniecommerce.entity.Product;
import com.re.miniecommerce.repository.CategoryRepository;
import com.re.miniecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
@RequiredArgsConstructor
public class DataInitializer implements CommandLineRunner {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    @Override
    public void run(String... args) {
        if (categoryRepository.count() > 0 || productRepository.count() > 0) {
            return;
        }

        Category phones = categoryRepository.save(new Category(null, "Điện thoại", "Thiết bị di động", null));
        Category laptops = categoryRepository.save(new Category(null, "Laptop", "Máy tính xách tay", null));
        Category accessories = categoryRepository.save(new Category(null, "Phụ kiện", "Tai nghe, chuột, bàn phím", null));

        productRepository.save(new Product(null, "iPhone 15", "Điện thoại cao cấp", 26990000D, 20, "https://via.placeholder.com/300x200?text=iPhone+15", phones));
        productRepository.save(new Product(null, "Samsung Galaxy S24", "Flagship Android", 22990000D, 15, "https://via.placeholder.com/300x200?text=Galaxy+S24", phones));
        productRepository.save(new Product(null, "MacBook Air M3", "Laptop mỏng nhẹ", 28990000D, 10, "https://via.placeholder.com/300x200?text=MacBook+Air", laptops));
        productRepository.save(new Product(null, "Dell Inspiron 15", "Laptop văn phòng", 15990000D, 18, "https://via.placeholder.com/300x200?text=Dell+Inspiron", laptops));
        productRepository.save(new Product(null, "AirPods Pro", "Tai nghe chống ồn", 4990000D, 25, "https://via.placeholder.com/300x200?text=AirPods+Pro", accessories));
        productRepository.save(new Product(null, "Logitech MX Master 3S", "Chuột không dây cao cấp", 2490000D, 30, "https://via.placeholder.com/300x200?text=MX+Master+3S", accessories));
    }
}

