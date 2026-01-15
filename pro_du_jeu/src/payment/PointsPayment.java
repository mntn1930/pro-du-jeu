package payment;

import exception.InsufficientFundsException;
import exception.PaymentFailedException;
import user.User;

public class PointsPayment implements PaymentMethod{
    
    @Override
    public void pay(User user, double amount) throws InsufficientFundsException{
        if(amount < 0){
            throw new PaymentFailedException();
        }
        if((user.getPoints() * 0.2) < amount){
            throw new InsufficientFundsException(amount);
        }
        else{
            user.setPoints(user.getPoints() - (int)amount);
            System.out.println("Le paiement par carte a bien été effectué");
        }
    }
    
}
