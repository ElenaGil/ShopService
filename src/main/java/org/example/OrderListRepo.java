package org.example;

import java.util.ArrayList;
import java.util.List;

public class OrderListRepo implements OrderRepoInterface{
    private List<Order> orders;

    public OrderListRepo() {
        this.orders = new ArrayList<>();
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public Order getOrderByID(String orderId) {
        for (Order order : orders) {
            if (order.orderId().equals(orderId)) {
                return order;
            }
        }
        return null;
    }

    public void setOrders(List<Order> orders) {
        this.orders = orders;
    }

    public void addToOrders(Order order) {
        this.orders.add(order);
    }

    public void removeFromOrders(Order order) {
        this.orders.remove(order);
    }

    public void removeOrderByID(String orderId) {
        orders.removeIf(order -> order.orderId().equals(orderId));
    }
}
