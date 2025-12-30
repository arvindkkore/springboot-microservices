package com.example.order.orderservice;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;        
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.RequestBody; 
import org.springframework.web.bind.annotation.RestController;
import com.example.order.orderservice.entity.OrderTable;

import java.util.List;
@RestController
public class OrderController {
    
    @Autowired
    private OrderService orderService;

    @GetMapping("/orders/{orderId}")
    public OrderTable getOrderById(@PathVariable Long orderId) {
        return orderService.getOrderById(orderId);
    }

    @PostMapping("/orders")
    public OrderTable addOrder(@RequestBody OrderTable order) {
        return orderService.addOrderTable(order);
    }

    @PutMapping("/orders")
    public OrderTable updateOrder(@RequestBody OrderTable order) {
        return orderService.updateOrderTable(order);
    }
    @DeleteMapping("/orders/{orderId}")
    public void deleteOrder(@PathVariable Long orderId) {
        orderService.deleteOrderTable(orderId);
    }


    @GetMapping("/orders")
    public List<OrderTable> getAllOrders() {
        System.out.println("Getting all orders");
        return orderService.getAllOrderTables();
    }
    
}