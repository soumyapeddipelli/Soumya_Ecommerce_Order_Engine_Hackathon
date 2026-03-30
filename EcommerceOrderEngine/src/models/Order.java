package models;

import java.util.*;

public class Order {
    public int orderId;
    public List<CartItem> items;
    public double total;
    public String status;

    public Order(int orderId, List<CartItem> items, double total) {
        this.orderId = orderId;
        this.items = items;
        this.total = total;
        this.status = "CREATED";
    }
}