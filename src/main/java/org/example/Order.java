package org.example;

import java.util.Objects;

public record Order(String orderId, Product product, int orderedQuantity) {
    @Override
    public String toString() {
        return "Order {" +
                ", product=" + product +
                ", orderedQuantity=" + orderedQuantity +
                "}\n";
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return orderedQuantity == order.orderedQuantity && Objects.equals(orderId, order.orderId) && Objects.equals(product, order.product);
    }

    @Override
    public int hashCode() {
        return Objects.hash(orderId, product, orderedQuantity);
    }
}
