package com.re.miniecommerce.dto;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class ShoppingCart {
    private final Map<Long, CartItem> items = new LinkedHashMap<>();

    public List<CartItem> getItems() {
        return new ArrayList<>(items.values());
    }

    public void addItem(CartItem item) {
        CartItem existing = items.get(item.getProductId());
        if (existing == null) {
            items.put(item.getProductId(), item);
            return;
        }
        existing.setQuantity(existing.getQuantity() + item.getQuantity());
    }

    public void updateQuantity(Long productId, int quantity) {
        if (quantity <= 0) {
            items.remove(productId);
            return;
        }
        CartItem item = items.get(productId);
        if (item != null) {
            item.setQuantity(quantity);
        }
    }

    public void removeItem(Long productId) {
        items.remove(productId);
    }

    public void clear() {
        items.clear();
    }

    public boolean isEmpty() {
        return items.isEmpty();
    }

    public Double getTotalAmount() {
        return items.values().stream()
                .mapToDouble(CartItem::getLineTotal)
                .sum();
    }
}

