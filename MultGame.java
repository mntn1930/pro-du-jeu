import java.time.LocalDate;
import java.util.UUID;

class MultGame extends Game
{
    boolean onlineMode;

    //Contsructeur 
    public MultGame(UUID id, String title, LocalDate releaseDate, double price, int nbPlayers, boolean subscription, String studio, String kind, boolean onlineMode) 
    {
        // Appelle le constructeur de Game
        super(id, title, releaseDate, price, nbPlayers, subscription, studio,kind);
        this.onlineMode = onlineMode;
    }
}