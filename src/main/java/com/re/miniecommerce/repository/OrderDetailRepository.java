package com.re.miniecommerce.repository;

import com.re.miniecommerce.dto.TopSellingProductDTO;
import com.re.miniecommerce.entity.OrderDetail;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderDetailRepository extends JpaRepository<OrderDetail, Long> {
    @Query("""
            select new com.re.miniecommerce.dto.TopSellingProductDTO(
                p.id,
                p.name,
                coalesce(sum(od.quantity), 0),
                coalesce(sum(od.quantity * od.price), 0)
            )
            from OrderDetail od
            join od.product p
            group by p.id, p.name
            order by sum(od.quantity) desc
            """)
    List<TopSellingProductDTO> findTopSellingProducts(Pageable pageable);

    @Query("select coalesce(sum(od.quantity * od.price), 0) from OrderDetail od")
    Double sumRevenue();
}

