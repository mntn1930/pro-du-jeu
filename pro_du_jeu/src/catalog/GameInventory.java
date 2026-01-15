package catalog;

import java.util.List;

import game.Game;

 public interface GameInventory<T>
{
    public void addGame(Game game);
    public void removeGame(Game game);

    public void displayInventory(List<T> items);
}