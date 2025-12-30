package com.example.order.orderservice;

import com.example.order.orderservice.entity.OrderTable;

import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepository extends JpaRepository<OrderTable, Long> {
 
}