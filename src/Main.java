public class Main {

    public static void main(String[] args) {

        Beverage drink = new Espresso();
        drink = new Milk(drink);
        drink = new Sugar(drink);

        System.out.println(drink.getDescription());
        System.out.println("Cost: $" + drink.cost());

        IPaymentProcessor paypal = new PayPalPaymentProcessor();
        paypal.processPayment(50);

        StripePaymentService stripe = new StripePaymentService();
        IPaymentProcessor stripeAdapter = new StripePaymentAdapter(stripe);
        stripeAdapter.processPayment(100);

    }

}