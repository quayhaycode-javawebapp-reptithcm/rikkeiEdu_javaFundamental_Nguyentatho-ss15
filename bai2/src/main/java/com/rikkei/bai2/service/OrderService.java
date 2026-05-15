package com.rikkei.bai2.service;

import com.rikkei.bai2.entity.Order;
import com.rikkei.bai2.repository.OrderRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class OrderService {

    private final OrderRepository orderRepository;

    public String cancelOrder(Long orderId) {

        if (orderId == null || orderId <= 0) {
            throw new IllegalArgumentException("Order ID không hợp lệ");
        }

        Order order = orderRepository.findById(orderId)
                .orElseThrow(() ->
                        new RuntimeException("Không tìm thấy đơn hàng"));

        if ("DELIVERED".equals(order.getStatus())) {
            throw new RuntimeException(
                    "Không thể hủy đơn đã giao thành công");
        }

        int updatedRows =
                orderRepository.cancelFraudulentOrder(orderId);

        if (updatedRows == 0) {
            throw new RuntimeException("Hủy đơn thất bại");
        }

        return "Hủy đơn thành công";
    }
}