interface IPaymentProcessor {

    void processPayment(double amount);

}

class PayPalPaymentProcessor implements IPaymentProcessor {

    public void processPayment(double amount) {
        System.out.println("PayPal payment: $" + amount);
    }

}