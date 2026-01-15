import catalog.*;
import exception.GameAlreadyOwnedException;
import exception.InsufficientFundsException;
import game.Game;
import game.SoloGame;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;
import java.util.UUID;
import journalisation.LogConfig;
import payment.*;
import platform.GamePlatform;
import subject.News;
import subject.Promotion;
import user.Account;
import user.User;

public class Main {

    public static void payProcess(GameCatalog gameCatalog, GamePlatform gamePlatform){
        String name;
        Game game;
        Scanner sc = new Scanner(System.in);
        String method = "";
        CardPayment cardPay = new CardPayment();
        PointsPayment pointsPay = new PointsPayment();
        gameCatalog.displayCatalog();
        System.out.println("Entrez le nom du jeu que vous voulez acheter:");
        name = sc.nextLine();
        game = gameCatalog.findByName(name);
        System.out.println("Choisissez votre moyen de paiement:");
        System.out.println("1-Carte");
        System.out.println("2-Points");
        method = sc.nextLine();
        switch(method){
            case "1":
                try {
                    gamePlatform.getCurrentUser().setMethod(cardPay);
                    gamePlatform.getCurrentUser().buy(game);
                } catch (GameAlreadyOwnedException e) {
                    System.out.println("Vous avez déjà acheté ce jeu; il est dans votre bibliothèque");
                } catch (InsufficientFundsException e) {
                    System.out.println("Vous n'avez pas assez de fonds dans votre carte bancaire");
                }
                break;
            case "2":
               try {
                    gamePlatform.getCurrentUser().setMethod(pointsPay);
                    gamePlatform.getCurrentUser().buy(game);
                } catch (GameAlreadyOwnedException e) {
                    System.out.println("Vous avez déjà acheté ce jeu; il est dans votre bibliothèque");
                } catch (InsufficientFundsException e) {
                    System.out.println("Vous n'avez pas assez de points ");
                }
                break;
            default:
                System.out.println("Choix invalide!! Veuillez recommencer!!");
        }

    }
    public static void playProcess(GamePlatform platform) 
    {
        if (!platform.isLoggedIn()) 
        {
            System.out.println("Erreur : Vous devez être connecté pour jouer.");
            return;
        }

        Scanner sc = new Scanner(System.in);
        User joueur = platform.getCurrentUser();
    
        // 1. Affichage des jeux possédés
        System.out.println("\n--- VOS JEUX POSSÉDÉS ---");
        joueur.getLibrary().displayInventory(joueur.getLibrary().getGamesOwned());
    
        // 2. Sélection du jeu
        System.out.println("À quel jeu voulez-vous jouer ? (Entrez le nom)");
        String jeuChoisi = sc.nextLine();
    
        // 3. Vérification de la possession
        boolean gameCheck = false;
        for (Game g : joueur.getLibrary().getGamesOwned()) 
        {
            if (g.getTitle().equalsIgnoreCase(jeuChoisi)) 
            {
                gameCheck = true;
                break;
            }
        }

        // 4. Blocage si le jeu n'est pas possédé
        if (gameCheck) 
        {
            System.out.println("Lancement de [" + jeuChoisi + "] en cours...");
        
            int xpGagne = 25;
            joueur.addExperience(xpGagne);
            platform.save(); // Sauvegarde le niveau et l'XP dans le JSON
        
            System.out.println("Session terminée ! + " + xpGagne + " XP.");
            System.out.println("Statut : Niveau " + joueur.getLevel() + " (" + joueur.getExperience() + " XP)");
        
            java.util.logging.Logger.getLogger(Main.class.getName())
            .info("PROGRESSION : " + joueur.getPseudo() + " a gagné " + xpGagne + " XP sur " + jeuChoisi);
        } 
        else 
        {
            System.out.println("Erreur : Vous ne possédez pas le jeu '" + jeuChoisi + "'. Achetez-le d'abord !");
        }
    }
    public static void main(String[] args) 
    {
        //Engine startup
        LogConfig.init();
        GamePlatform platform = new GamePlatform();
        Scanner scanner = new Scanner(System.in);
        String commande = "";
        GameCatalog gameCatalog = new GameCatalog();
        UUID u1 = UUID.randomUUID();
        UUID u2 = UUID.randomUUID();
        SoloGame fortnite = new SoloGame(u1, "fortnitet", LocalDate.now(), 5.0, 1, false, "1d", "guerre", 10);
        SoloGame fortnite6 = new SoloGame(u2, "fortnite2", LocalDate.now(), 8.0, 1, false, "1d", "guerre", 10);
        SoloGame fortnite2 = new SoloGame(u1, "fortnitet", LocalDate.now(), 23.0, 1, false, "1d", "guerre", 10);
        SoloGame fortnite4 = new SoloGame(u1, "fortnitet", LocalDate.now(), 6.0, 1, false, "1d", "guerre", 10);
        ArrayList<Game> list = new ArrayList<>();
        list.add(fortnite);
        list.add(fortnite4);
        ArrayList<Observer> ob = new ArrayList<>();
        ob.add(gameCatalog);
        Promotion prom = new Promotion(list, null, null, 0.2, "solde hiver", ob );
        Account compte = new Account("trb@gmail.com", "bonjour");
        User user = new User("trf",u1,LocalDate.now(),compte,15.0);
        CardPayment card = new CardPayment();
        user.setMethod(card);
        gameCatalog.addGame(fortnite);
        //gameCatalog.addGame(fortnite4);
        gameCatalog.addGame(fortnite6);
       // gameCatalog.addGame(fortnite2);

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
                    if (platform.isLoggedIn()) 
                    {
                        System.out.println("a: Afficher votre bibliothèque");
                        System.out.println("b: Acheter un jeu");
                    }
                    System.out.println("g: Voir le catalogue de jeux"); 
                    System.out.println("q: Entrer dans le jeu");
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
                        platform.getCurrentUser().getLibrary().displayInventory(platform.getCurrentUser().getLibrary().getGamesOwned());
                        News news = new News("Nouveau jeu", "sort le 2 janvier", ob);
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
                    payProcess(gameCatalog,platform);
                    break;
                case "x":
                    System.out.println("Merci d'avoir utilisé PRO DU JEU. Au revoir !");
                    break;
                case "q":
                    playProcess(platform);
                    break;
                default:
                    System.out.println("Choix invalide.");
                    break;
            }
        }
        scanner.close();
    }
}