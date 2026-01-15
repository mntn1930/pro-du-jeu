package subject;
import java.util.ArrayList;

import catalog.Observer;

public class News implements Subject{
    
    private String title;
    private String description;
    private ArrayList<Observer> observers = new ArrayList<>();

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
            o.update(this);
        }
    }
    
    public News(){
        this.title = null;
        this.description = null;
    }
    public News(String title, String description, ArrayList<Observer> observers){

        this.title = title;
        this.description = description;
        this.observers = observers;
        notifyObservers();
    }

   
    public String getTitle(){
        return this.title;
    }
    public String getDescription(){
        return this.description;
    }
}
