package com.re.miniecommerce.specification;

import com.re.miniecommerce.dto.ProductSearchCriteria;
import com.re.miniecommerce.entity.Product;
import org.springframework.data.jpa.domain.Specification;

public final class ProductSpecifications {
    private ProductSpecifications() {
    }

    public static Specification<Product> byCriteria(ProductSearchCriteria criteria) {
        return Specification.where(nameContains(criteria.getName()))
                .and(minPrice(criteria.getMinPrice()))
                .and(maxPrice(criteria.getMaxPrice()))
                .and(categoryId(criteria.getCategoryId()));
    }

    private static Specification<Product> nameContains(String name) {
        return (root, query, cb) -> {
            if (name == null || name.isBlank()) {
                return cb.conjunction();
            }
            return cb.like(cb.lower(root.get("name")), "%" + name.toLowerCase() + "%");
        };
    }

    private static Specification<Product> minPrice(Double minPrice) {
        return (root, query, cb) -> minPrice == null ? cb.conjunction() : cb.greaterThanOrEqualTo(root.get("price"), minPrice);
    }

    private static Specification<Product> maxPrice(Double maxPrice) {
        return (root, query, cb) -> maxPrice == null ? cb.conjunction() : cb.lessThanOrEqualTo(root.get("price"), maxPrice);
    }

    private static Specification<Product> categoryId(Long categoryId) {
        return (root, query, cb) -> categoryId == null ? cb.conjunction() : cb.equal(root.get("category").get("id"), categoryId);
    }
}

