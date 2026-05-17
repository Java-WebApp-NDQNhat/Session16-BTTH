package com.re.miniecommerce.service;

import com.re.miniecommerce.dto.CheckoutForm;
import com.re.miniecommerce.dto.ShoppingCart;
import com.re.miniecommerce.entity.Order;
import com.re.miniecommerce.entity.OrderDetail;
import com.re.miniecommerce.entity.Product;
import com.re.miniecommerce.exception.InsufficientStockException;
import com.re.miniecommerce.repository.OrderDetailRepository;
import com.re.miniecommerce.repository.OrderRepository;
import com.re.miniecommerce.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;
    private final ProductRepository productRepository;

    @Transactional
    public Order placeOrder(CheckoutForm form, ShoppingCart cart) {
        if (cart == null || cart.isEmpty()) {
            throw new IllegalStateException("Giỏ hàng đang trống");
        }

        Order order = new Order();
        order.setCustomerName(form.getCustomerName());
        order.setCustomerEmail(form.getCustomerEmail());
        order.setCustomerPhone(form.getCustomerPhone());
        order.setShippingAddress(form.getShippingAddress());
        order.setNote(form.getNote());
        order.setCreatedAt(LocalDateTime.now());
        order.setStatus("NEW");
        order.setTotalAmount(cart.getTotalAmount());
        order = orderRepository.save(order);

        for (var item : cart.getItems()) {
            Product product = productRepository.findById(item.getProductId())
                    .orElseThrow(() -> new IllegalArgumentException("Không tìm thấy sản phẩm: " + item.getProductName()));
            if (product.getQuantity() == null) {
                product.setQuantity(0);
            }
            if (product.getQuantity() < item.getQuantity()) {
                throw new InsufficientStockException(product.getName(), product.getQuantity(), item.getQuantity());
            }
            product.setQuantity(product.getQuantity() - item.getQuantity());

            OrderDetail detail = new OrderDetail();
            detail.setOrder(order);
            detail.setProduct(product);
            detail.setQuantity(item.getQuantity());
            detail.setPrice(item.getUnitPrice());
            orderDetailRepository.save(detail);
        }

        return order;
    }
}

