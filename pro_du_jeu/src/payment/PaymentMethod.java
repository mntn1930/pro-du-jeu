package payment;

import exception.InsufficientFundsException;
import user.User;

public interface PaymentMethod {
    void pay(User user, double amount) throws InsufficientFundsException;
}
