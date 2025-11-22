package ocp2.goodModel;

public class PayPalPayment implements PaymentMethod {

    public void processPayment(double amount) {
        System.out.println("Processing paypal method" + amount + "EURO");
    }
}
