package payment;

import exception.InsufficientFundsException;
import exception.PaymentFailedException;
import user.User;

public class CardPayment implements PaymentMethod{
    
    @Override
    public void pay(User user, double amount) throws InsufficientFundsException{
        if(amount < 0){
            throw new PaymentFailedException();
        }
        if(user.getCurrentAccount() < amount){
            throw new InsufficientFundsException(amount);
        }
        else{
            user.setCurrentAccount(user.getCurrentAccount() - amount);
            System.out.println("Le paiement par carte a bien été effectué");
        }
    }
}
