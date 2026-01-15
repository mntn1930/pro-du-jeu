package catalog;
import game.Game;
import java.util.ArrayList;
import java.util.List;
import subject.News;
import subject.Promotion;

public class GameCatalog implements Observer, GameInventory<Game>{

    private ArrayList<Game> gameList = new ArrayList<>();
    
    @Override
    public void updateGames(Promotion prom){
        for(Game game : prom.getGames()){
            if(game.isOnSale()){
                System.out.println(game.getTitle() + " est déjà en promotion !!");
            }
            else{
                game.setOnSale(prom.getValue());
            }
        }
    }
    
    @Override
    public void update(News news){
        System.out.println(news.getTitle());
        System.out.println(news.getDescription());
    }

    @Override
    public void updatePurchase(ArrayList<Game> games){
        for(Game game : games){
            game.setLifeTime(game.getLifeTime() - 1);
            if(!game.isAvailable()){
                gameList.remove(game);
            }
        }
    }

    @Override
    public void addGame(Game game){
        gameList.add(game);
        System.out.println("jeu");
    }

    @Override
    public void removeGame(Game game){
        gameList.remove(game);
    }

    //Fonction to display the GameCatalog
    @Override
    public void displayInventory(List<Game> gameList)
    {
        if(this.gameList.isEmpty())
        {
            System.out.println("Votre bibliothèque est vide");
        }
        else
        {
            for(Game g: gameList)
            {
                System.out.println(g.toString());
            }
        }
    }
    public void displayCatalog() {
    this.displayInventory(this.gameList); // On appelle votre fonction avec la liste privée
}
}
