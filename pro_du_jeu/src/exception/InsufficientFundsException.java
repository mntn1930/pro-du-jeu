package exception;

public class InsufficientFundsException extends Exception
{
    private double missingAmount;

    public InsufficientFundsException(double missingAmount) 
    {
        super("Solde insuffisant ! Il vous manque : " + missingAmount + "€");
        this.missingAmount = missingAmount;
    }
}