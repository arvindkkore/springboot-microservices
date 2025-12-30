package com.example.order.orderservice;
import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import com.example.order.orderservice.entity.Order;

@Service
public class OrderService {

    @Autowired
    public OrderRepository orderRepository;

    public Order getOrderById(Long orderId) {
        return orderRepository.findById(orderId).orElse(null);
    }
    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }
    public Order addOrder(Order order) {
        return orderRepository.save(order);
    }

    public Order updateOrder(Order order) {
        return orderRepository.save(order);
    }

    public void  deleteOrder(Long orderId) {
        orderRepository.deleteById(orderId);
    }
}
