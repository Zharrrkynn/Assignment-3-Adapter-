package assig3;


public class Shop {
    private final PaymentProcessor paymentProcessor;

    public Shop(PaymentProcessor paymentProcessor) {
        this.paymentProcessor = paymentProcessor;
    }

    public void checkout(double amount) {
        System.out.println("Starting checkout...");
        paymentProcessor.processPayment(amount);
        System.out.println("Checkout complete!");
    }
}
