package com.warehouse.bst;

import com.warehouse.order.Order;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;

class OrderBSTTest {

    @Test
    void testInorderTraversal() {

        OrderBST tree = new OrderBST();

        int[] priorities = {5, 3, 8, 1, 10, 5};

        for (int priority : priorities) {
            Order order = new Order();
            order.setPriorityLevel(priority);
            tree.insert(order);
        }

        List<Integer> actual = tree.inorder()
                .stream()
                .map(Order::getPriorityLevel)
                .toList();

        List<Integer> expected = List.of(1, 3, 5, 5, 8, 10);

        assertEquals(expected, actual);
    }

    @Test
    void testHighestAndLowestPriority() {

        OrderBST tree = new OrderBST();

        int[] priorities = {5, 3, 8, 1, 10};

        for (int priority : priorities) {
            Order order = new Order();
            order.setPriorityLevel(priority);
            tree.insert(order);
        }

        assertEquals(10, tree.findHighest().getPriorityLevel());
        assertEquals(1, tree.findLowest().getPriorityLevel());
    }


}