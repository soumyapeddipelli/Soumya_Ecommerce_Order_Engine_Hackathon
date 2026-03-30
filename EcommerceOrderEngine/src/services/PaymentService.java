package services;

import java.util.Random;

public class PaymentService {

    private boolean failMode = false;

    public void enableFailureMode() {
        failMode = true;
    }

    public boolean processPayment(double amount) {
        if (failMode) return false;
        return new Random().nextBoolean();
    }
}