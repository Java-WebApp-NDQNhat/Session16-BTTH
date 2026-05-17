package com.re.miniecommerce.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class CartItem {
    private Long productId;
    private String productName;
    private Double unitPrice;
    private Integer quantity;
    private String imageUrl;
    private String categoryName;

    public Double getLineTotal() {
        return unitPrice * quantity;
    }
}

