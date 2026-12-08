package com.warehouse.order;

import com.warehouse.customer.Customer;
import com.warehouse.customer.CustomerRepository;
import org.springframework.stereotype.Service;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;
import com.warehouse.bst.OrderBST;
import java.util.ArrayList;
import java.util.List;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final CustomerRepository customerRepository;

    public OrderService(OrderRepository orderRepository,
                        CustomerRepository customerRepository) {
        this.orderRepository = orderRepository;
        this.customerRepository = customerRepository;
    }

    public List<Order> getAllOrders() {
        List<Order> orders = new ArrayList<>();

        orderRepository.findAll().forEach(orders::add);

        return orders;
    }

    public Order saveOrder(Order order) {

        if (order.getPriorityLevel() < 1 ||
                order.getPriorityLevel() > 10) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Priority must be between 1 and 10");
        }

        if (order.getCustomer() == null ||
                order.getCustomer().getId() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Customer ID is required");
        }

        if (order.getOrderDate() == null) {
            throw new ResponseStatusException(
                    HttpStatus.BAD_REQUEST,
                    "Order date is required");
        }

        Customer customer = customerRepository
                .findById(order.getCustomer().getId())
                .orElseThrow(() -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found"));

        order.setCustomer(customer);
        order.setId(null);

        return orderRepository.save(order);
    }

    private OrderBST buildPriorityTree() {
        OrderBST tree = new OrderBST();

        for (Order order : orderRepository.findAll()) {
            tree.insert(order);
        }

        return tree;
    }

    public List<Order> getOrdersByPriority() {
        return buildPriorityTree().inorder();
    }

    public Order getHighestPriority() {
        Order order = buildPriorityTree().findHighest();

        if (order == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No orders found");
        }

        return order;
    }

    public Order getLowestPriority() {
        Order order = buildPriorityTree().findLowest();

        if (order == null) {
            throw new ResponseStatusException(
                    HttpStatus.NOT_FOUND,
                    "No orders found");
        }

        return order;
    }
}
