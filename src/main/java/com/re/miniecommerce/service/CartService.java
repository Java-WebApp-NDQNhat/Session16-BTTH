package com.re.miniecommerce.service;

import com.re.miniecommerce.dto.CartItem;
import com.re.miniecommerce.dto.ShoppingCart;
import com.re.miniecommerce.entity.Product;
import com.re.miniecommerce.repository.ProductRepository;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class CartService {
    public static final String CART_SESSION_KEY = "shoppingCart";

    private final ProductRepository productRepository;

    public ShoppingCart getCart(HttpSession session) {
        ShoppingCart cart = (ShoppingCart) session.getAttribute(CART_SESSION_KEY);
        if (cart == null) {
            cart = new ShoppingCart();
            session.setAttribute(CART_SESSION_KEY, cart);
        }
        return cart;
    }

    @Transactional(readOnly = true)
    public void addProduct(HttpSession session, Long productId, int quantity) {
        Product product = productRepository.findById(productId)
                .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm"));
        ShoppingCart cart = getCart(session);
        cart.addItem(new CartItem(
                product.getId(),
                product.getName(),
                product.getPrice(),
                quantity,
                product.getImageUrl(),
                product.getCategory() == null ? null : product.getCategory().getName()
        ));
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    public void updateQuantity(HttpSession session, Long productId, int quantity) {
        ShoppingCart cart = getCart(session);
        cart.updateQuantity(productId, quantity);
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    public void removeItem(HttpSession session, Long productId) {
        ShoppingCart cart = getCart(session);
        cart.removeItem(productId);
        session.setAttribute(CART_SESSION_KEY, cart);
    }

    public void clear(HttpSession session) {
        ShoppingCart cart = getCart(session);
        cart.clear();
        session.setAttribute(CART_SESSION_KEY, cart);
    }
}


