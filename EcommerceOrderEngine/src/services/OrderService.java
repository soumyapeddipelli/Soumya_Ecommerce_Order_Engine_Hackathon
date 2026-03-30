package services;

import models.*;
import java.util.*;

public class OrderService {

    private List<Order> orders = new ArrayList<>();
    private int orderCounter = 1;

    public void placeOrder(CartService cs, PaymentService ps) {

        List<CartItem> cart = cs.getCartItems();
        if (cart.isEmpty()) return;

        double total = 0;
        for (CartItem c : cart) {
            total += c.product.price * c.quantity;
        }

        Order order = new Order(orderCounter++, new ArrayList<>(cart), total);

        boolean paid = ps.processPayment(total);

        if (!paid) {
            for (CartItem c : cart) {
                c.product.stock += c.quantity;
            }
            System.out.println("Rollback done");
            return;
        }

        order.status = "PAID";
        orders.add(order);
        cs.clearCart();

        System.out.println("Order placed ID: " + order.orderId);
    }

    public void viewOrders() {
        for (Order o : orders) {
            System.out.println("Order " + o.orderId + " Status: " + o.status);
        }
    }

    public void cancelOrder(int id) {
        for (Order o : orders) {
            if (o.orderId == id) {
                o.status = "CANCELLED";
            }
        }
    }

    public void returnProduct(int id) {
        cancelOrder(id);
    }
}