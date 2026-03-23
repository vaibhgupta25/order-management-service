package com.example.order.service;

import com.example.order.models.Order;
import com.example.order.requestDto.OrderRequest;
import com.example.order.requestDto.UpdateStatusRequest;

import java.util.List;

public interface OrderService {
    public Order createOrder(OrderRequest request);

    public Order getOrder(String orderId);

    public Order updateStatus(String orderId, UpdateStatusRequest statusRequest);

    public List<Order> getAllOrders();
}
