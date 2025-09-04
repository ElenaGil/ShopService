package org.example;

import java.util.HashMap;
import java.util.Map;

public class ProductRepo {
    private static Map<Product, Integer> products;

    public ProductRepo() {
        products = new HashMap<>();
    }

    public static Map<Product, Integer> getAllProducts() {
        products.forEach((product, amount)->{
            System.out.println(product + "  // REST: " + amount);
        });
        return products;
    }

    public Product getProductByID(int productId) {
        for (Product product : products.keySet()) {
            if (product.id() == productId) {
                return product;
            }
        }
        return null;
    }

    public void setProducts(HashMap<Product, Integer> products) {
        ProductRepo.products = products;
    }

    public void addNewProduct(Product product, int quantity) {
        products.put(product, quantity);
    }

    public void  reduceProductQuantity(Product product, int quantity) {
        products.replace(product, products.get(product) - quantity);
        System.out.println(product.name() + ": " + products.get(product) + " left");
    }

    public void removeProduct(Product product) {
        products.remove(product);
    }

    public int getProductAmount(Product product) {
        return products.get(product);
    }

    @Override
    public String toString() {
        return "ProductRepo {" +
                "products: \n" + products.keySet() +
                '}';
    }
}
