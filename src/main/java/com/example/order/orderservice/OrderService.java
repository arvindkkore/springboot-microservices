package com.example.order.orderservice;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.order.orderservice.entity.OrderTable;

@Service
public class OrderService {

    @Autowired
    public OrderRepository orderRepository;

    public OrderTable getOrderById(Long orderId) {
        return orderRepository.findById(orderId).orElse(null);
    }
    public List<OrderTable> getAllOrderTables() {
        return Optional.ofNullable(orderRepository.findAll()).orElse(new ArrayList<OrderTable>());
    }
    public OrderTable addOrderTable(OrderTable order) {
        return orderRepository.save(order);
    }

    public OrderTable updateOrderTable(OrderTable order) {
        return orderRepository.save(order);
    }

    public void  deleteOrderTable(Long orderId) {
        orderRepository.deleteById(orderId);
    }
}
