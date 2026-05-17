package com.re.miniecommerce.service;

import com.re.miniecommerce.dto.ProductSearchCriteria;
import com.re.miniecommerce.entity.Category;
import com.re.miniecommerce.entity.Product;
import com.re.miniecommerce.repository.CategoryRepository;
import com.re.miniecommerce.repository.ProductRepository;
import com.re.miniecommerce.specification.ProductSpecifications;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository productRepository;
    private final CategoryRepository categoryRepository;

    public Page<Product> search(ProductSearchCriteria criteria, Pageable pageable) {
        Specification<Product> specification = ProductSpecifications.byCriteria(criteria == null ? new ProductSearchCriteria() : criteria);
        return productRepository.findAll(specification, pageable);
    }

    public List<Product> findAll() {
        return productRepository.findAllByOrderByNameAsc();
    }

    public Product findById(Long id) {
        return productRepository.findByIdWithCategory(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm"));
    }

    public List<Category> findCategories() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    @Transactional
    public Product save(Product product) {
        if (product.getCategory() != null && product.getCategory().getId() != null) {
            Category category = categoryRepository.findById(product.getCategory().getId())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy danh mục"));
            product.setCategory(category);
        }
        return productRepository.save(product);
    }

    @Transactional
    public void delete(Long id) {
        productRepository.deleteById(id);
    }
}



