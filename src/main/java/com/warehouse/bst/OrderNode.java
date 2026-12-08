package com.warehouse.bst;

import com.warehouse.order.Order;

public class OrderNode {

    Order data;
    OrderNode left;
    OrderNode right;

    public OrderNode(Order data) {
        this.data = data;
    }
}