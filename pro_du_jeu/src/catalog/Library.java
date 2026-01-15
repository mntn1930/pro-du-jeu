package catalog;
import java.util.List;

import game.Game;

import java.util.ArrayList;

public class Library implements GameInventory<Game>
{
    private List<Game> gamesOwned = new ArrayList<>();

    //Add a game
    @Override
    public void addGame(Game game)
    {
        this.gamesOwned.add(game);
    }
    //Delete a game
    @Override
    public void removeGame(Game game) {
        this.gamesOwned.remove(game);
    }
    //Display the library of the User
    @Override
    public void displayInventory(List<Game> gamesOwned)
    {
        if(gamesOwned.isEmpty())
        {
            System.out.println("Votre bibliothèque est vide");
        }
        else
        {
            for(Game g: gamesOwned)
            {
                System.out.println(g.toString());
            }
        }
    }
    public List<Game> getGamesOwned(){
        return gamesOwned;
    }
}