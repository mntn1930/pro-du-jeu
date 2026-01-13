import java.util.ArrayList;

public class News implements Subject{
    
    private String title;
    private String description;
    private ArrayList<Game> observers;

    public News(){
        this.title = null;
        this.description = null;
    }
    public News(String title, String description, ArrayList<Game> observers){

        this.title = title;
        this.description = description;
        this.observers = observers;
    }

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
            o.update();
        }
    }
}
