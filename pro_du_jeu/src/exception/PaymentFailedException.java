package exception;

public class PaymentFailedException extends RuntimeException{
    
    public PaymentFailedException(){
        super("Le paiement est non valide");
    }
}
