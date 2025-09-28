package assig3;

public class Main {
    public static void main(String[] args) {
        ExternalPaymentService externalService = new ExternalPaymentService();
        PaymentProcessor adapter = new PaymentAdapter(externalService);
        Shop shop = new Shop(adapter);
        shop.checkout(100.0);
    }
}
