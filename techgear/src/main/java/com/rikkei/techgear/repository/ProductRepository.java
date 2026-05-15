package com.rikkei.techgear.repository;

import com.rikkei.techgear.dto.ProductSummaryDTO;
import com.rikkei.techgear.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Long> {
    List<Product> findByNameContaining(String name);



    @Query("SELECT p FROM Product p WHERE p.price >= :minPrice")
    List<Product> findProductsMinPrice(@Param("minPrice") Double minPrice);

//    List<Product> findAll();

    Page<Product> findAllBy(Pageable pageable);

    @Query("SELECT new com.rikkei.techgear.dto.ProductSummaryDTO(p.name, p.price, p.stock, p.category) FROM Product p")
    List<ProductSummaryDTO> getAllProductSummaryDTO();

}
