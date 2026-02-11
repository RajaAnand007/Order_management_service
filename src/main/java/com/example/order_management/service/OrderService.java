package com.example.order_management.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.example.order_management.entity.Order;
import com.example.order_management.entity.OrderStatus;
import com.example.order_management.exception.InvalidStatusTransitionException;
import com.example.order_management.exception.OrderNotFoundException;


@Service
public class OrderService {

    private final Map<String, Order> orderStore = new HashMap<>();

    public Order createOrder(String customerName, Double amount) {
        String orderId = UUID.randomUUID().toString();
        Order order = new Order(orderId, customerName, amount, OrderStatus.NEW);
        orderStore.put(orderId, order);
        return order;
    }

    public Order getOrderById(String orderId) {
        Order order = orderStore.get(orderId);
        if (order == null) {
            throw new OrderNotFoundException("Order not found: " + orderId);
        }
        return order;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orderStore.values());
    }

    public Order updateOrderStatus(String orderId, OrderStatus newStatus) {
        Order order = getOrderById(orderId);

        if (order.getStatus() == OrderStatus.NEW && newStatus == OrderStatus.PROCESSING ||
            order.getStatus() == OrderStatus.PROCESSING && newStatus == OrderStatus.COMPLETED) {
            order.setStatus(newStatus);
            return order;
        }

        throw new InvalidStatusTransitionException(
                "Invalid status transition from " + order.getStatus() + " to " + newStatus);
    }
}
    

