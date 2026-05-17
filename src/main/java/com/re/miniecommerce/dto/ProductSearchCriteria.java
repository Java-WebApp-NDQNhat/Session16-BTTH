package com.re.miniecommerce.dto;

import lombok.Data;

@Data
public class ProductSearchCriteria {
    private String name;
    private Double minPrice;
    private Double maxPrice;
    private Long categoryId;
}

