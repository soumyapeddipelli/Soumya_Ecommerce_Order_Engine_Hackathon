package services;

import models.Product;
import java.util.*;

public class ProductService {

    private Map<Integer, Product> products = new HashMap<>();

    public synchronized void addProduct(int id, String name, double price, int stock) {
        if (products.containsKey(id)) {
            System.out.println("Duplicate ID!");
            return;
        }
        products.put(id, new Product(id, name, price, stock));
    }

    public Product getProduct(int id) {
        return products.get(id);
    }

    public void viewProducts() {
        for (Product p : products.values()) {
            System.out.println(p.id + " " + p.name + " ₹" + p.price + " Stock:" + p.stock);
        }
    }

    public void lowStockAlert() {
        for (Product p : products.values()) {
            if (p.stock < 5) {
                System.out.println("Low stock: " + p.name);
            }
        }
    }
}