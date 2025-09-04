package org.example;

import java.math.BigDecimal;
import java.util.List;
import java.util.Scanner;

public class ShopService {
    private final ProductRepo productRepo = new ProductRepo();
    private final OrderListRepo orderListRepo = new OrderListRepo();
    private final Scanner sc = new Scanner(System.in);
    private int orderCounter = 0;

    public void makeOrder() {
        displayInformation();
        System.out.println("How many product positions do you want to add to your order? => ");
        int positionsCounter = sc.nextInt();

        for (int i = 0; i < positionsCounter; i++) {
            System.out.println("Enter ID for product" + (i+1) + " : ");
            int productId = sc.nextInt();

            System.out.println("Enter desired quantity of this product: ");
            int quantity = sc.nextInt();

            Product desiredProduct = productRepo.getProductByID(productId);

            if (checkIfEnoughAvailable(desiredProduct, quantity)) {
                Order order = new Order(createOrderID(), desiredProduct, quantity);
                orderListRepo.addToOrders(order);
                System.out.println(desiredProduct.name() + " added to your order.");

                productRepo.reduceProductQuantity(desiredProduct, quantity);
            } else {
                System.out.println("This product will not be added to your order because it is not available in the desired quantity.");
            }
        }
        System.out.println("Your order placed!");
    }

    private void displayInformation() {
        System.out.println("--- ASSORTMENT ---");
        ProductRepo.getAllProducts();

        System.out.println("\n--- WELCOME TO THE ORDER SERVICE ---\n");
    }

    public void showOrderList() {
        System.out.println("\nYou ordered:");
        List<Order> orderList = orderListRepo.getAllOrders();
        BigDecimal orderSum = BigDecimal.ZERO;
        for (Order order : orderList) {
            orderSum = orderSum.add(order.product().price());
        }
        System.out.println(orderList);
        System.out.println("Order sum: " + orderSum);
    }

    private String createOrderID() {
        orderCounter++;
        return "O0" + orderCounter;
    }

    private boolean checkIfEnoughAvailable(Product product, int desiredQuantity) {
        return productRepo.getProductAmount(product) >= desiredQuantity;
    }

}
