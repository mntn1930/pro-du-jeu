import java.util.List;
import java.util.ArrayList;

class Library implements GameInventory<Game>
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
    public void displayCatalog() 
    {
        System.out.println("--- Ma Bibliothèque Personnelle ---");
        //Appel de la fonction implémenter pour afficher
        displayInventory(this.gamesOwned);
    }
}