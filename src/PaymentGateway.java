
public interface PaymentGateway {

    void pay(double amount);

    // Default method
    default void paymentMessage() {

        System.out.println(
                "Payment processed through Payment Gateway."
        );
    }
}
