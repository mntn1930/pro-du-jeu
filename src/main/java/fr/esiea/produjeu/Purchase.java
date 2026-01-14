
import java.time.LocalDate;
import java.util.ArrayList;

public class Purchase implements Subject{
    
    private ArrayList<Game> purchases = new ArrayList<Game>();
    private ArrayList<Observer> observers = new ArrayList<Observer>();
    private LocalDate datePurchase;
    private double amount;
    private User user;

    @Override
    public void addObserver(Observer o){
        observers.add(o);
    }

    @Override
    public void removeObserver(Observer o){
        observers.remove(o);
    }

    @Override
    public void notifyObservers(){
        for(Observer o : observers){
            o.updatePurchase(purchases);
        }
    }
    public Purchase(User user, ArrayList<Game> purchases){
        for(Game game : purchases){
            try {
                user.buy(game);
                notifyObservers();
            } catch (GameAlreadyOwnedException e) {
                System.out.println(e.getMessage());
            } catch(InsufficientFundsException e) {
                System.out.println(e.getMessage());
            }

        }
    }
    
}
