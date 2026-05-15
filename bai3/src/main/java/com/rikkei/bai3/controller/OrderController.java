package com.rikkei.bai3.controller;

import com.rikkei.bai3.entity.Order;
import com.rikkei.bai3.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping
    public String getOrders(

            @RequestParam(defaultValue = "1")
            Long userId,

            @RequestParam(defaultValue = "0")
            int page,

            @RequestParam(defaultValue = "5")
            int size,

            @RequestParam(defaultValue = "ALL")
            String status,

            @RequestParam(defaultValue = "createdAt")
            String sortBy,

            @RequestParam(defaultValue = "desc")
            String direction,

            Model model
    ) {

        Page<Order> orderPage =
                orderService.getOrders(
                        userId,
                        page,
                        size,
                        status,
                        sortBy,
                        direction
                );

        model.addAttribute(
                "orders",
                orderPage.getContent()
        );

        model.addAttribute(
                "currentPage",
                orderPage.getNumber()
        );

        model.addAttribute(
                "totalPages",
                orderPage.getTotalPages()
        );

        model.addAttribute(
                "status",
                status
        );

        model.addAttribute(
                "sortBy",
                sortBy
        );

        model.addAttribute(
                "direction",
                direction
        );

        return "orders";
    }
}