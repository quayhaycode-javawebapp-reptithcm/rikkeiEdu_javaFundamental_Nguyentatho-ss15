package com.rikkei.techgear.service;

import com.rikkei.techgear.dto.ProductSummaryDTO;
import com.rikkei.techgear.entity.Product;
import com.rikkei.techgear.repository.ProductRepository;
import lombok.AllArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@AllArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;

    public void addProduct(Product product) {
        productRepository.save(product);
    }

    @Override
    public List<Product> searchProduct(String keyword) {
        return productRepository.findByNameContaining(keyword);
    }

    @Override
    public List<Product> findProductsMinPrice(Double minPrice) {
        return productRepository.findProductsMinPrice(minPrice);
    }

    @Override
    public Page<Product> findAllProducts(Integer page, Integer size) {

        Pageable pageable =
                PageRequest.of(page, size,
                        Sort.by("price").descending());

        return productRepository.findAll(pageable);
    }

    @Override
    public List<ProductSummaryDTO> getAllProductsSummaryDTO() {
        return productRepository.getAllProductSummaryDTO();
    }
}