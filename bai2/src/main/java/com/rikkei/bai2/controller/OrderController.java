package com.rikkei.bai2.controller;

import com.rikkei.bai2.service.OrderService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderService orderService;

    @GetMapping("/cancel/{orderId}")
    public String cancelOrder(@PathVariable Long orderId) {

        return orderService.cancelOrder(orderId);
    }
}