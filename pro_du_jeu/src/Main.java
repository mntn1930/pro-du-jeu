import catalog.*;
import exception.GameAlreadyOwnedException;
import exception.InsufficientFundsException;
import game.SoloGame;
import java.time.LocalDate;
import java.util.Scanner;
import java.util.UUID;
import journalisation.LogConfig;
import payment.CardPayment;
import platform.GamePlatform;
import user.Account;
import user.User;

public class Main {
    public static void main(String[] args) 
    {
        //Engine startup
        LogConfig.init();
        GamePlatform platform = new GamePlatform();
        Scanner scanner = new Scanner(System.in);
        String commande = "";
        GameCatalog gameCatalog = new GameCatalog();
        UUID u1 = UUID.randomUUID();
        SoloGame fortnite = new SoloGame(u1, "fortnitet", LocalDate.now(), 5.0, 1, false, "1d", "guerre", 10);
        Account compte = new Account("trb@gmail.com", "bonjour");
        User user = new User("trf",u1,LocalDate.now(),compte,15.0);
        CardPayment card = new CardPayment();
        user.setMethod(card);
        gameCatalog.addGame(fortnite);

        System.out.println("=== BIENVENUE SUR PRO DU JEU ===");
        
        while (!commande.equals("x")) 
        {
            System.out.println("Tapez 'h' pour voir la liste des commandes.");
            commande = scanner.nextLine();

            switch (commande) 
            {
                case "h":
                    System.out.println("c: Création du compte");
                    System.out.println("i: Connexion utilisateur ");
                    System.out.println("a: Afficher votre bibliothèque");
                    System.out.println("g: Voir le catalogue de jeux");
                    System.out.println("b: Acheter un jeu");
                    System.out.println("x. Quitter");
                    System.out.print("Votre choix : ");
                    break;
                case "c":
                    platform.register();
                    break;
                case "i":
                    platform.login();
                    break;
                case "a":
                    if (platform.isLoggedIn()) 
                    {
                        System.out.println("Bibliothèque de " + platform.getCurrentUser().getPseudo() + ":");
                    } 
                    else 
                    {
                        System.out.println("Erreur : Vous devez être connecté pour accéder à votre bibliothèque.");
                    }
                    break;
                case "g":
                    gameCatalog.displayCatalog();
                    break;
                case "b":
                    try {
                        user.buy(fortnite);
                    } catch (GameAlreadyOwnedException e) {
                        System.out.println("déja acheté");
                    } catch (InsufficientFundsException e){
                        System.out.println("pas assez d'argent");
                    }
                    break;
                case "x":
                    System.out.println("Merci d'avoir utilisé PRO DU JEU. Au revoir !");
                    break;
                default:
                    System.out.println("Choix invalide.");
                    break;
            }
        }
        scanner.close();
    }
}