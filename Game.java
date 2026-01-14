import java.time.LocalDate;
import java.util.UUID;

abstract class Game
{
    UUID id;
    String title;
    LocalDate releaseDate;
    protected double price;
    int nbPlayers;
    boolean subscription;
    String studio;
    String kind;
    int lifeTime;
    //GameState state;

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
        this.lifeTime = lifeTime;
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
}