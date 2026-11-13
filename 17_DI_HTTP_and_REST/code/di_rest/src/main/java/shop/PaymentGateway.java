package shop;

public interface PaymentGateway {
    /** @return a payment reference; throws PaymentException when the payment is declined */
    String charge(String customerId, long cents);
}
