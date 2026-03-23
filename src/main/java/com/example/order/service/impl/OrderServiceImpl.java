package com.example.order.service.impl;

import com.example.order.enums.OrderStatus;
import com.example.order.models.*;
import com.example.order.requestDto.OrderRequest;
import com.example.order.customException.*;

import com.example.order.requestDto.UpdateStatusRequest;
import com.example.order.service.OrderService;
import org.springframework.stereotype.Service;

import java.util.*;

@Service
public class OrderServiceImpl implements OrderService {

    private final Map<String, Order> orderStore = new HashMap<>();

    public Order createOrder(OrderRequest request) {

        if (request.getAmount() <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        String orderId = UUID.randomUUID().toString();

        Order order = new Order(
                orderId,
                request.getCustomerName(),
                request.getAmount(),
                OrderStatus.NEW
        );

        orderStore.put(orderId, order);
        return order;
    }

    public Order getOrder(String orderId) {
        Order order = orderStore.get(orderId);

        if (order == null) {
            throw new OrderNotFoundException("Order not found");
        }
        return order;
    }

    public List<Order> getAllOrders() {
        return new ArrayList<>(orderStore.values());
    }

    public Order updateStatus(String orderId, UpdateStatusRequest statusRequest) {
        Order order = getOrder(orderId);

        if(order == null) {
            throw new OrderNotFoundException("Order not found");
        }

        OrderStatus newStatus;

        try {
            newStatus = OrderStatus.valueOf(statusRequest.getStatus().toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new InvalidStatusException("Invalid status value");
        }

        if (order.getStatus() == OrderStatus.NEW && newStatus == OrderStatus.PROCESSING) {
            order.setStatus(newStatus);
        }
        else if (order.getStatus() == OrderStatus.PROCESSING && newStatus == OrderStatus.COMPLETED) {
            order.setStatus(newStatus);
        }
        else {
            throw new InvalidStatusException("Invalid status transition");
        }

        return order;
    }
}