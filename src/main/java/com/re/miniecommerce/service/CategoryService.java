package com.re.miniecommerce.service;

import com.re.miniecommerce.entity.Category;
import com.re.miniecommerce.exception.CategoryHasProductsException;
import com.re.miniecommerce.repository.CategoryRepository;
import com.re.miniecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class CategoryService {
    private final CategoryRepository categoryRepository;
    private final ProductRepository productRepository;

    public List<Category> findAll() {
        return categoryRepository.findAllByOrderByNameAsc();
    }

    public Category findById(Long id) {
        return categoryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy danh mục"));
    }

    @Transactional
    public Category save(Category category) {
        return categoryRepository.save(category);
    }

    @Transactional
    public Category update(Category category) {
        return categoryRepository.save(category);
    }

    @Transactional
    public void delete(Long id) {
        Category category = findById(id);
        if (productRepository.existsByCategory_Id(id)) {
            throw new CategoryHasProductsException("Không thể xóa danh mục '" + category.getName() + "' vì đang có sản phẩm");
        }
        categoryRepository.delete(category);
    }
}

