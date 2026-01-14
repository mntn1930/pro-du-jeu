import java.time.LocalDate;
import java.util.UUID;

abstract class Game
{
    UUID id;
    String title;
    LocalDate releaseDate;
    protected double price;
    int nbPlayers;
    int lifeTime;
    boolean subscription;
    String studio;
    String kind;
<<<<<<< HEAD
    boolean available;
    boolean onSale;
=======
    int lifeTime;
    //GameState state;
>>>>>>> main

    public Game(UUID id, String title, LocalDate releaseDate, double price, int nbPlayers, boolean subscription, String studio, String kind, int lifeTime)
    {
        this.id = id;
        this.title = title;
        this.releaseDate = releaseDate;
        this.price = price;
        this.nbPlayers = nbPlayers;
        this.subscription = subscription;
        this.studio = studio;
        this.kind = kind;
<<<<<<< HEAD
        this.available = true;
        this.onSale = false;
=======
        this.lifeTime = lifeTime;
>>>>>>> main
    }

    //Getter
    public UUID getId()
    {
        return id;
    }
    public String getTitle()
    {
        return title;
    }

    public String toString()
    {
        return " title: "+title+" releaseDate: "+releaseDate+" price:"+price+" Nombre Joueurs: "+nbPlayers+" subscription: "+subscription+" studio: "+studio+" Kind: "+kind+" Lifetime: "+lifeTime;
    }

    public boolean isAvailable(){
        if(this.lifeTime <= 0)
            return false;
        return true;
    }
    public boolean isOnSale(){
        return this.onSale;
    }
    public void setOnSale(double value){
        this.price = price * (1 - value);
        this.onSale = true;
    }
    public void setAvailable(boolean available){
        this.available = available;
    }
    public void endOnSale(double value){
        this.price = this.price / (1 - value);
    }

    public int getLifeTime(){
        return this.lifeTime;
    }

    public void setLifeTime(int value){
        this.lifeTime = value;
    }
}