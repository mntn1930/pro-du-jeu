import java.time.LocalDate;
import java.util.UUID;

class User
{
    String pseudo;
    UUID idUser;
    LocalDate registerDate;
    Account userAccount;
    double currentAccount;

    public User(String pseudo, UUID idUser, LocalDate registerDate, Account userAccount, double currentAccount)
    {
        this.pseudo = pseudo;
        this.idUser = idUser;
        this.registerDate = registerDate;
        this.userAccount = userAccount;
        this.currentAccount = currentAccount;
    }

    //Method buy a changer*
    public void buy(Game game)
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