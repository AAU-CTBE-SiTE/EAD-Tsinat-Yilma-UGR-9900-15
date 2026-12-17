package com.site.order_service.service;

import com.site.order_service.model.Order;
import com.site.order_service.repository.OrderRepository;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public List<Order> getAllOrders() {
        return orderRepository.findAll();
    }

    public List<Order> getOrdersByCustomerId(String customerId) {
        return orderRepository.findByCustomerId(customerId);
    }

    public Order createOrder(Order order) {
        order.setId(null);
        return orderRepository.save(order);
    }

    public Order updateOrder(String id, Order order) {
        Order currentOrder = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order with ID " + id + " is not found"));
        currentOrder.setCustomerId(order.getCustomerId());
        currentOrder.setProduct(order.getProduct());
        currentOrder.setAmount(order.getAmount());
        return orderRepository.save(currentOrder);
    }

    public void deleteOrder(String id) {
        Order currentOrder = orderRepository.findById(id)
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Order with ID " + id + " is not found"));
        orderRepository.delete(currentOrder);
    }
}
