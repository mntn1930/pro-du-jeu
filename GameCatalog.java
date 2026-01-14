import java.util.ArrayList;

public class GameCatalog implements Observer, GameInventory{

    private ArrayList<Game> gameList = new ArrayList<>();
    
    @Override
    public void updateGames(ArrayList<Game> games){
        
    }
    
    @Override
    public void update(){

    }

    @Override
    public void updatePurchase(ArrayList<Game> games){

    }

    @Override
    public void addGame(Game game){
        gameList.add(game);
        System.out.println("jeu ajouter");
    }

    @Override
    public void removeGame(Game game){
        gameList.remove(game);
    }

    //Fonction to display the GameCatalog
    public void displayCatalog()
    {
        for(Game game: this.gameList)
        {
            System.out.println(game.display());
        }
    }
}
