
class GameAlreadyOwnedException extends Exception
{
    public GameAlreadyOwnedException(String title)
    {
        super("Vous possédez déjà le jeu: " + title);
    }
}