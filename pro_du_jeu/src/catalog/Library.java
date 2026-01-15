package catalog;

import game.Game;
import java.io.File;
import java.util.List;
import java.util.ArrayList;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

public class Library implements GameInventory<Game>
{
    private final ObjectMapper mapper = new ObjectMapper();
    private final File fichier = new File("library.json");

    private List<Game> gamesOwned = new ArrayList<>();

    public Library(){
        this.gamesOwned = loadFromFile();
    }
    //Add a game
    @Override
    public void addGame(Game game)
    {
        this.gamesOwned.add(game);
        save();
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
    private List<Game> loadFromFile(){
        try {
            if(fichier.exists()){
                return mapper.readValue(
                    fichier,
                    new TypeReference<List<Game>>() {}
                );

            }
        } catch (Exception e) {
            throw new RuntimeException("Erreur de chargement JSON", e);
        }
        return new ArrayList<>();
    }

    private void save(){
        try {
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(fichier, gamesOwned);
        } catch (Exception e) {
            throw new RuntimeException("Erreur sauvegarde JSON", e);
        }
    }
}