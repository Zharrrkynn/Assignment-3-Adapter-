package assig3;

public class PaymentAdapter implements PaymentProcessor {
    private final ExternalPaymentService externalService;

    public PaymentAdapter(ExternalPaymentService externalService) {
        this.externalService = externalService;
    }

    @Override
    public void processPayment(double amount) {
        externalService.makeTransaction(amount);
    }
}
