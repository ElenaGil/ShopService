package org.example;

import java.util.List;

public interface OrderRepoInterface {
    void addToOrders(Order order);
    void removeFromOrders(Order order);
    void removeOrderByID(String orderId);
    Order getOrderByID (String orderId);
    List<Order> getAllOrders();
}
