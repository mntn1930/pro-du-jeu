import java.util.ArrayList;

public class Purchase implements Subject{
    
    private ArrayList<Game> purchases = new ArrayList<Game>();
    private ArrayList<Observer> observers = new ArrayList<Observer>();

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
}
