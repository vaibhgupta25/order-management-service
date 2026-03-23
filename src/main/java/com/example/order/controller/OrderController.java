package com.example.order.controller;

import com.example.order.models.Order;
import com.example.order.requestDto.UpdateStatusRequest;
import com.example.order.response.ApiResponse;
import com.example.order.service.OrderService;
import com.example.order.requestDto.OrderRequest;

import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {


    private final OrderService orderService;

    OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    // 1. Create Order
    @PostMapping
    public ResponseEntity<ApiResponse<Order>> createOrder(@Valid @RequestBody OrderRequest request) {
        Order order = orderService.createOrder(request);
        return ResponseEntity.status(HttpStatus.CREATED).body(ApiResponse.success("Order Created Successfully", order)); // CREATED
    }

    // 2. Get Order by ID
    @GetMapping("/{orderId}")
    public ResponseEntity<ApiResponse<Order>> getOrder(@PathVariable String orderId){
        Order order = orderService.getOrder(orderId);
        return ResponseEntity.ok(ApiResponse.success("Order Fetched successfully", order));
    }

    // 3. Update Status
    @PutMapping("/{orderId}/status")
    public ResponseEntity<ApiResponse<Order>> updateStatus(@PathVariable String orderId, @RequestBody UpdateStatusRequest status)  {
        Order order = orderService.updateStatus(orderId, status);
        return ResponseEntity.ok(ApiResponse.success("Status Updated Successfully!", order));
    }

    // 4. Get All Orders
    @GetMapping
    public ResponseEntity<ApiResponse<List<Order>>> getAllOrders() {
        List<Order> orders = orderService.getAllOrders();
        return ResponseEntity.ok(ApiResponse.success("All orders Fetched Successfully", orders));
    }
}