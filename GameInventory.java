import java.util.List;

interface GameInventory<T>
{
    public void addGame(Game game);
    public void removeGame(Game game);

    default public void displayInventory(List<T> items)
    {
        if (items.isEmpty()) 
        {
            System.out.println("L'inventaire est vide.");
        } 
        else 
        {
            for(T item : items)
            {
                System.out.println(item.toString());
            }
        }
    }
}