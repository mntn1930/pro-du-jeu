import java.time.LocalDate;
import java.util.UUID;

class User
{
    String pseudo;
    UUID idUser;
    LocalDate registerDate;
    Account userAccount;
    double currentAccount;
    Library library;

    public User(String pseudo, UUID idUser, LocalDate registerDate, Account userAccount, double currentAccount, Library library)
    {
        this.pseudo = pseudo;
        this.idUser = idUser;
        this.registerDate = registerDate;
        this.userAccount = userAccount;
        this.currentAccount = currentAccount;
        this.library = library;
    }

    //Method buy a changer*
    public void buy(Game game) throws GameAlreadyOwnedException
    {
        if(currentAccount-game.price<0)
        {
            System.out.println("Echec de la transaction solde insuffisant");
        }
        else
        {
            currentAccount = currentAccount-game.price;
        }
    }

}