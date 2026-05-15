package com.rikkei.bai4.repository;

import com.rikkei.bai4.entity.Product;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.*;
import org.springframework.data.repository.query.Param;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

    long countByCategoryNameAndStatus(
            String categoryName,
            String status
    );

    @Transactional
    @Modifying(clearAutomatically = true,
            flushAutomatically = true)
    @Query("""
            UPDATE Product p
            SET p.price =
                p.price - (
                    p.price * :discount / 100
                )
            WHERE p.categoryName = :categoryName
            AND p.status = 'ACTIVE'
            """)
    int updateDiscountByCategory(

            @Param("categoryName")
            String categoryName,

            @Param("discount")
            Double discount
    );
}