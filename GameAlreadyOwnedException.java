class GameAlreadyOwnedException extends Exception
{
    private String title;
    public GameAlreadyOwnedException(String title)
    {
        super("Vous possédez déjà le jeu: " + title);
    }
}