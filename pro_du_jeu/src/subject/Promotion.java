package subject;
import java.time.LocalDate;
import java.util.ArrayList;

import catalog.Observer;
import game.Game;


public class Promotion implements Subject{
    
    private ArrayList<Observer> observers = new ArrayList<>();
    private ArrayList<Game> games;
    private LocalDate startDate;
    private LocalDate endDate;
    private double value;
    private String title;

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
            o.updateGames(this);
        }
    }
    public Promotion(ArrayList<Game> games, LocalDate startDate, LocalDate endDate, double value, String title, ArrayList<Observer> observers){
        this.games = games;
        this.startDate = startDate;
        this.endDate = endDate;
        this.value = value;
        this.title = title;
        this.observers = observers;
        notifyObservers();
    } 

    public ArrayList<Game> getGames(){
        return this.games;
    }
    public double getValue(){
        return this.value;
    }
}
