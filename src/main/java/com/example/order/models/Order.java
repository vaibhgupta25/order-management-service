package com.example.order.models;

import com.example.order.enums.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
public class Order {
    private String orderId;
    private String customerName;
    private Double amount;
    private OrderStatus status;
}
