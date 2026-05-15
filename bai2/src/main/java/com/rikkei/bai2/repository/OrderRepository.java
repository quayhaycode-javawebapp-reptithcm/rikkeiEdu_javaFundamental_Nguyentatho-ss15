package com.rikkei.bai2.repository;

import com.rikkei.bai2.entity.Order;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {

    @Modifying
    @Transactional
    @Query(""" 
           UPDATE Order o
           SET o.status = 'CANCELLED'
           WHERE o.id = :orderId
           AND o.status <> 'DELIVERED'
           """)
    int cancelFraudulentOrder(@Param("orderId") Long orderId);
}