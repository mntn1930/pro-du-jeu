package user;
import catalog.Library;
import exception.GameAlreadyOwnedException;
import exception.InsufficientFundsException;
import game.Game;
import java.time.LocalDate;
import java.util.UUID;

import com.fasterxml.jackson.annotation.JsonIgnore;

import payment.PaymentMethod;

public class User
{
    String pseudo;
    UUID idUser;
    LocalDate registerDate;
    Account userAccount;
    int points;
    double currentAccount;
    Library library = new Library();
    PaymentMethod method;

    public User(String pseudo, UUID idUser, LocalDate registerDate, Account userAccount, double currentAccount)
    {
        this.pseudo = pseudo;
        this.idUser = idUser;
        this.registerDate = registerDate;
        this.userAccount = userAccount;
        this.currentAccount = currentAccount;
        this.method = null;
    }
    public User(){

    }
    public UUID getIdUser(){
        return this.idUser;
    }
    public double getCurrentAccount(){
        return currentAccount;
    }
    public void setCurrentAccount(double amount){
        this.currentAccount = amount;
    }
    public int getPoints(){
        return points;
    }
    public void setPoints(int points){
        this.points = points;
    }

    public void setMethod(PaymentMethod method){
        this.method = method;
    }

    //Method buy a changer*
    public void buy(Game game) throws GameAlreadyOwnedException, InsufficientFundsException{
        if(library.getGamesOwned().contains(game)){
            throw new GameAlreadyOwnedException(game.getTitle());
        }
        else{
            method.pay(this, game.getPrice());
            library.addGame(game);
        }
    }

    public String getPseudo()
    {
        return this.pseudo;
    }
    public Account getUserAccount()
    {
        return this.userAccount;
    }
    @JsonIgnore
    public Library getLibrary(){
        return this.library;
    }

}