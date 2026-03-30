package services;

import models.*;
import java.util.*;

public class CartService {

    private List<CartItem> cart = new ArrayList<>();
    private ProductService ps;

    public CartService(ProductService ps) {
        this.ps = ps;
    }

    public synchronized void addToCart(int id, int qty) {
        Product p = ps.getProduct(id);

        if (p == null || p.stock < qty) {
            System.out.println("Stock not available");
            return;
        }

        p.stock -= qty;
        cart.add(new CartItem(p, qty));
    }

    public void removeFromCart(int id) {
        Iterator<CartItem> it = cart.iterator();

        while (it.hasNext()) {
            CartItem c = it.next();

            if (c.product.id == id) {
                c.product.stock += c.quantity;
                it.remove();
            }
        }
    }

    public List<CartItem> getCartItems() {
        return cart;
    }

    public void viewCart() {
        for (CartItem c : cart) {
            System.out.println(c.product.name + " x " + c.quantity);
        }
    }

    public void clearCart() {
        cart.clear();
    }
}