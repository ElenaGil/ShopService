package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public class OrderMapRepo implements OrderRepoInterface {
    Map<String, Order> orders;

    @Override
    public void addToOrders(Order order) {
        orders.put(order.orderId(), order);
    }

    @Override
    public void removeFromOrders(Order order) {
        orders.remove(order.orderId());
    }

    @Override
    public void removeOrderByID(String orderId) {
        orders.remove(orderId);
    }

    @Override
    public Order getOrderByID(String orderId) {
        return orders.get(orderId);
    }

    @Override
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders.values());
    }
}
