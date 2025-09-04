package org.example;

import java.math.BigDecimal;

public class Main {
    public static void main(String[] args) {
        ShopService shopService = new ShopService();
        ProductRepo productRepo = new ProductRepo();

        Product milk = new Product(1, "Milch", new BigDecimal("1.09"), "3,5% Fett, 1l");
        Product sugar = new Product(2, "Zucker", new BigDecimal("0.99"), "Zucker, 1kg");
        Product butter = new Product(3, "Butter", new BigDecimal("2.19"), "Marken Butter, 250g");
        Product bread = new Product(4, "Brot", new BigDecimal("1.69"), "Weizenbrot, 500g");
        Product apple = new Product(5, "Aepfel", new BigDecimal("2.99"), "Aepfel rot, 1kg");
        Product potato = new Product(6, "Kartoffel", new BigDecimal("2.99"), "Mehlig, 2kg");
        Product fish = new Product(7, "Herring", new BigDecimal("1.99"), "Herring Fisch 200g");

        productRepo.addNewProduct(milk, 12);
        productRepo.addNewProduct(sugar, 10);
        productRepo.addNewProduct(butter, 45);
        productRepo.addNewProduct(bread, 15);
        productRepo.addNewProduct(fish, 5);
        productRepo.addNewProduct(apple, 8);
        productRepo.addNewProduct(potato, 12);

        shopService.makeOrder();
        shopService.showOrderList();
    }
}