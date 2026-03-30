package ecommerce;

import services.*;
import utils.Logger;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        ProductService ps = new ProductService();
        CartService cs = new CartService(ps);
        OrderService os = new OrderService();
        PaymentService pay = new PaymentService();
        CouponService coupon = new CouponService();

        while (true) {

            System.out.println("\n1 Add Product");
            System.out.println("2 View Products");
            System.out.println("3 Add to Cart");
            System.out.println("4 Remove from Cart");
            System.out.println("5 View Cart");
            System.out.println("6 Apply Coupon");
            System.out.println("7 Place Order");
            System.out.println("8 Cancel Order");
            System.out.println("9 View Orders");
            System.out.println("10 Low Stock Alert");
            System.out.println("11 Return Product");
            System.out.println("12 View Logs");
            System.out.println("13 Failure Mode");
            System.out.println("14 Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    ps.addProduct(sc.nextInt(), sc.next(), sc.nextDouble(), sc.nextInt());
                    break;

                case 2:
                    ps.viewProducts();
                    break;

                case 3:
                    cs.addToCart(sc.nextInt(), sc.nextInt());
                    break;

                case 4:
                    cs.removeFromCart(sc.nextInt());
                    break;

                case 5:
                    cs.viewCart();
                    break;

                case 6:
                    System.out.println("Enter coupon:");
                    break;

                case 7:
                    os.placeOrder(cs, pay);
                    break;

                case 8:
                    os.cancelOrder(sc.nextInt());
                    break;

                case 9:
                    os.viewOrders();
                    break;

                case 10:
                    ps.lowStockAlert();
                    break;

                case 11:
                    os.returnProduct(sc.nextInt());
                    break;

                case 12:
                    Logger.viewLogs();
                    break;

                case 13:
                    pay.enableFailureMode();
                    break;

                case 0:
                    System.exit(0);
            }
        }
    }
}