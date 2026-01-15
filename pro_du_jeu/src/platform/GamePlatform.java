package platform;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;
import journalisation.*;

import catalog.Library;
import user.Account;
import user.User;
import java.util.logging.Logger;

import java.time.LocalDate;

public class GamePlatform
{
    private User currentUser = null;
    private List<User> listUser = new ArrayList<User>();
    //GameCatalog listGame;

    private static final Logger LOGGER = Logger.getLogger(GamePlatform.class.getName());

    //Fonction to login
    public void login()
    {
        String pseudo;
        String password;
        Scanner sc = new Scanner(System.in);
        System.out.println("Saisissez le pseudo:");
        pseudo = sc.nextLine();
        System.out.println("Saisissez le mot de passe:");
        password = sc.nextLine();
        for(User testUser : listUser)
        {
            if(testUser.getPseudo().equals(pseudo) && testUser.getUserAccount().getPassWord().equals(password))
            {
                this.currentUser = testUser;
                LOGGER.info("Connexion réussie : " + pseudo);
                System.out.println("Bienvenue " + testUser.getPseudo());
                break;
            }
            else
            {
                LOGGER.warning("Échec de connexion pour le pseudo : " + pseudo);
                System.out.println("Utilisateur inexistant");
            }
        }
    }
    //Create new User
    public void register()
    {
        String pseudo;
        String mdp;
        String email;
        Scanner sc = new Scanner(System.in);
        System.out.println("Saisissez le pseudo:");
        pseudo = sc.nextLine();
        System.out.println("Saisissez votre email:");
        email = sc.nextLine();
        System.out.println("Saisissez le mot de passe:");
        mdp = sc.nextLine();

        Account newAccount = new Account(email, mdp);
        
        //Create User
        User newUser = new User(pseudo, UUID.randomUUID(), LocalDate.now(), newAccount, 10);
        //Add User in the List
        listUser.add(newUser);
        System.out.println("Inscription reussie pour : " + pseudo);
    }

    public boolean isLoggedIn() 
    {
        return currentUser != null;
    }
    public User getCurrentUser() 
    {
        return currentUser;
    }
}