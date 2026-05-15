package com.rikkei.techgear.controller;

import com.rikkei.techgear.service.ProductService;
import lombok.AllArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
@RequestMapping("/products")
@AllArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping
    public String showProducts(Model model) {

        model.addAttribute(
                "products",
                productService.findAllProducts(0, 5)
        );

        return "list-products";
    }

    @GetMapping("/search")
    public String searchProducts(
            @RequestParam("keyword") String keyword,
            Model model
    ) {

        model.addAttribute(
                "searchProducts",
                productService.searchProduct(keyword)
        );

        return "list-products";
    }
}