
import java.util.ArrayList;

public interface Observer {
    
    void updateGames(Promotion prom);
    void update(News news);
    void updatePurchase(ArrayList<Game> games);
}
