package catalog;
import java.util.ArrayList;

import game.Game;
import subject.News;
import subject.Promotion;

public interface Observer {
    
    void updateGames(Promotion prom);
    void update(News news);
    void updatePurchase(ArrayList<Game> games);
}
