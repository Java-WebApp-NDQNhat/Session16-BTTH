package com.re.miniecommerce.service;

import com.re.miniecommerce.dto.TopSellingProductDTO;
import com.re.miniecommerce.repository.OrderDetailRepository;
import com.re.miniecommerce.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class DashboardService {
    private final OrderRepository orderRepository;
    private final OrderDetailRepository orderDetailRepository;

    public Double totalRevenue() {
        Double revenue = orderRepository.sumRevenue();
        return revenue == null ? 0D : revenue;
    }

    public List<TopSellingProductDTO> topSellingProducts() {
        return orderDetailRepository.findTopSellingProducts(PageRequest.of(0, 5));
    }
}

