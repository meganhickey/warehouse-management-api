package com.warehouse.orderitem;

import com.warehouse.order.Order;
import com.warehouse.order.OrderRepository;
import com.warehouse.product.Product;
import com.warehouse.product.ProductRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.ArrayList;
import java.util.List;

@Service
public class OrderItemService {

    private final OrderItemRepository orderItemRepository;
    private final ProductRepository productRepository;
    private final OrderRepository orderRepository;

    public OrderItemService(OrderItemRepository orderItemRepository,
                            ProductRepository productRepository,
                            OrderRepository orderRepository) {
        this.orderItemRepository = orderItemRepository;
        this.productRepository = productRepository;
        this.orderRepository = orderRepository;
    }

    public List<OrderItem> getAllOrderItems() {
        List<OrderItem> items = new ArrayList<>();

        orderItemRepository.findAll().forEach(items::add);

        return items;
    }

    public OrderItem saveOrderItem(OrderItem item) {

        if (item.getQuantity() <= 0) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Quantity must be greater than zero");
        }

        if (item.getProduct() == null ||
                item.getProduct().getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Product ID is required");
        }

        if (item.getOrder() == null ||
                item.getOrder().getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order ID is required");
        }

        Product product = productRepository
                .findById(item.getProduct().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Product not found"));

        Order order = orderRepository
                .findById(item.getOrder().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Order not found"));

        item.setProduct(product);
        item.setOrder(order);
        item.setId(null);

        return orderItemRepository.save(item);
    }
}