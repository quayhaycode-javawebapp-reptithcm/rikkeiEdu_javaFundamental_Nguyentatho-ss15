package com.rikkei.techgear.service;

import com.rikkei.techgear.dto.ProductSummaryDTO;
import com.rikkei.techgear.entity.Product;
import org.springframework.data.domain.Page;

import java.util.List;

public interface ProductService {

    List<Product> searchProduct(String keyword);

    List<Product> findProductsMinPrice(Double minPrice);

    Page<Product> findAllProducts(Integer page, Integer size);

    List<ProductSummaryDTO> getAllProductsSummaryDTO();
}