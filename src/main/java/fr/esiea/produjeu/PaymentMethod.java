
public interface PaymentMethod {
    void pay(User user, double amount) throws InsufficientFundsException;
}
