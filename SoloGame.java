import java.time.LocalDate;
import java.util.UUID;

class SoloGame extends Game
{
    //Constructeur
    public SoloGame(UUID id, String title, LocalDate releaseDate, double price, int nbPlayers, boolean subscription, String studio, String kind) {
        // Appelle le constructeur de Game
        super(id, title, releaseDate, price, nbPlayers, subscription, studio, kind);
    }
    
    @Override
    public String Display()
    {
        return "Jeu solo" +"id: "+id+"+ title: "+title+" releaseDate: "+releaseDate+" price:"+price+" Nombre Joueurs: "+nbPlayers+" subscription: "+subscription+" studio: "+studio+" Kind: "+kind;
    }
}