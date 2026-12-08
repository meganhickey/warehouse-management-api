package com.warehouse.order;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.HttpStatus;
import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Order createOrder(@RequestBody Order order) {
        return orderService.saveOrder(order);
    }

    @GetMapping("/priority/inorder")
    public List<Order> getOrdersByPriority() {
        return orderService.getOrdersByPriority();
    }

    @GetMapping("/priority/highest")
    public Order getHighestPriority() {
        return orderService.getHighestPriority();
    }

    @GetMapping("/priority/lowest")
    public Order getLowestPriority() {
        return orderService.getLowestPriority();
    }
}