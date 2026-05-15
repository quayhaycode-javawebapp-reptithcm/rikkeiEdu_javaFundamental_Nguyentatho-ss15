package com.rikkei.bai4.service;

import com.rikkei.bai4.exception.InvalidDiscountException;
import com.rikkei.bai4.repository.ProductRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public String applyDiscount(
            String categoryName,
            Double discountPercentage
    ) {

        // ===== Bẫy 1 =====
        if (discountPercentage < 0
                || discountPercentage > 100) {

            throw new InvalidDiscountException(
                    "Discount phải từ 0 -> 100"
            );
        }

        // ===== Bẫy 2 =====
        long totalProducts =
                productRepository
                        .countByCategoryNameAndStatus(
                                categoryName,
                                "ACTIVE"
                        );

        if (totalProducts == 0) {

            return """
                    Không tìm thấy sản phẩm nào
                    để cập nhật
                    """;
        }

        int updatedRows =
                productRepository
                        .updateDiscountByCategory(
                                categoryName,
                                discountPercentage
                        );

        return """
                Cập nhật thành công
                """ + updatedRows + " sản phẩm";
    }
}