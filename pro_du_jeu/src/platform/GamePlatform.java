package platform;
import java.util.ArrayList;
import java.util.List;
import java.util.Scanner;
import java.util.UUID;
import journalisation.*;

import catalog.Library;
import game.Game;
import user.Account;
import user.User;
import java.util.logging.Logger;

import com.fasterxml.jackson.core.type.TypeReference;
import com.fasterxml.jackson.databind.ObjectMapper;

import java.io.File;
import java.time.LocalDate;

public class GamePlatform
{
    private final ObjectMapper mapper = new ObjectMapper();
    private final File fichier = new File("users.json");

    private User currentUser = null;
    private List<User> listUser;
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
    
    public GamePlatform(){
        this.listUser = loadFromFile();
    }

    private List<User> loadFromFile(){
        try {
            if(fichier.exists()){
                return mapper.readValue(
                    fichier,
                    new TypeReference<List<User>>() {}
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
                  .writeValue(fichier, listUser);
        } catch (Exception e) {
            throw new RuntimeException("Erreur sauvegarde JSON", e);
        }
    }

    public void addUser(User user)
    {
        this.listUser.add(user);
        save();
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
        addUser(newUser);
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