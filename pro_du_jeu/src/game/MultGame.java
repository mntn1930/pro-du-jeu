package game;
import java.time.LocalDate;
import java.util.UUID;

public class MultGame extends Game
{
    boolean onlineMode;

    //Contsructeur 
    public MultGame(UUID id, String title, LocalDate releaseDate, double price, int nbPlayers, boolean subscription, String studio, String kind, int lifeTime, boolean onlineMode) 
    {
        // Appelle le constructeur de Game
        super(id, title, releaseDate, price, nbPlayers, subscription, studio,kind, lifeTime);
        this.onlineMode = onlineMode;
    }
    @Override
    public String toString()
    {
        return "Jeu Multijoueur"+" title: "+title+" releaseDate: "+releaseDate+" price:"+price+" Nombre Joueurs: "+nbPlayers+" subscription: "+subscription+" studio: "+studio+" Kind: "+kind+"LifeTime: "+lifeTime+" Online: "+onlineMode;
    }
}