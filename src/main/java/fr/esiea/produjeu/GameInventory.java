
import java.util.List;

interface GameInventory<T>
{
    public void addGame(Game game);
    public void removeGame(Game game);

    public void displayInventory(List<T> items);
}