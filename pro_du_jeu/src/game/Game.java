package game;

import java.time.LocalDate;
import java.util.Objects;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

public class Game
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
    public boolean available;
    public boolean onSale;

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
        this.available = true;
        this.onSale = false;
        this.lifeTime= lifeTime;
    }
    public Game(){

    }
    //Getter
    public UUID getId(){
        return id;
    }

    public String getTitle(){
        return title;
    }

    public String toString()
    {
        return " title: "+title+" releaseDate: "+releaseDate+" price:"+price+" Nombre Joueurs: "+nbPlayers+" subscription: "+subscription+" studio: "+studio+" Kind: "+kind+" Lifetime: "+lifeTime;
    }

    @JsonIgnore
    public boolean isAvailable(){
        if(this.lifeTime <= 0)
            return false;
        return true;
    }
    
    @JsonIgnore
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
    public double getPrice(){
        return price;
    }

    @Override
    public boolean equals(Object o){
        if(this == o)
            return true;
        if(getClass() != o.getClass() || o == null)
            return false;
        Game other = (Game)o;
        return Objects.equals(this.id, other.getId())&&Objects.equals(title, other.getTitle());
    }

    @Override 
    public int hashCode(){
        return Objects.hash(id,title);
    }

}