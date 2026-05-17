package com.re.miniecommerce.exception;

import lombok.Getter;

public class InsufficientStockException extends RuntimeException {
    private final String productName;
    private final Integer available;
    private final Integer requested;

    public InsufficientStockException(String productName, Integer available, Integer requested) {
        super("Sản phẩm " + productName + " không đủ số lượng");
        this.productName = productName;
        this.available = available;
        this.requested = requested;
    }

}

