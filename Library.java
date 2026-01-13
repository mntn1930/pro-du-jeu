import java.util.List;
import java.util.ArrayList;

class Library implements GameInventory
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
}