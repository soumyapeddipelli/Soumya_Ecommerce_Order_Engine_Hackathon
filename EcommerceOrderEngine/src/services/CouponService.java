package services;

public class CouponService {

    public double applyCoupon(String code, double total) {

        if (code.equals("SAVE10")) {
            return total * 0.9;
        }

        if (code.equals("FLAT200")) {
            return total - 200;
        }

        return total;
    }
}