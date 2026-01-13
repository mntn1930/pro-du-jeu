import java.util.ArrayList;

public interface Observer {
    
    public void updateGames(ArrayList<Game> games);
    public void update();
    public void updatePurchase(ArrayList<Game> games);
}
