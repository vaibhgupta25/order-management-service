package com.example.order.service;

import com.example.order.customException.OrderNotFoundException;
import com.example.order.models.Order;
import com.example.order.requestDto.OrderRequest;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

@SpringBootTest
public class OrderServiceTest {

    @Autowired
    private OrderService orderService;

    @Test
    public void testOrderCreated() {
        OrderRequest orderRequest = new OrderRequest("Vaibhav", 500.0);

        Order order = orderService.createOrder(orderRequest);

        Assertions.assertNotNull(order);
        Assertions.assertNotNull(order.getOrderId());
        Assertions.assertEquals(order.getCustomerName(), orderRequest.getCustomerName());
        Assertions.assertEquals(order.getAmount(), orderRequest.getAmount());
    }

    @Test
    void shouldThrowExceptionWhenOrderNotFound() {

        Assertions.assertThrows(OrderNotFoundException.class, () -> {
            orderService.getOrder("invalid-id");
        });
    }
}
