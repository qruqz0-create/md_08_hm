class StripePaymentService {

    public void makeTransaction(double amount) {
        System.out.println("Stripe payment: $" + amount);
    }

}

class StripePaymentAdapter implements IPaymentProcessor {

    private StripePaymentService stripe;

    public StripePaymentAdapter(StripePaymentService stripe) {
        this.stripe = stripe;
    }

    public void processPayment(double amount) {
        stripe.makeTransaction(amount);
    }

}
