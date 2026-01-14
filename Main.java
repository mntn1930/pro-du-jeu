import java.time.LocalDate;
import java.util.Scanner;
import java.util.UUID;

public class Main {
    public static void main(String[] args) 
    {
        //Engine startup
        GamePlatform platform = new GamePlatform();
        Scanner scanner = new Scanner(System.in);
        String commande;

        System.out.println("=== BIENVENUE SUR PRO DU JEU ===");
        System.out.println("Tapez '-h' pour voir la liste des commandes.");
        commande = scanner.nextLine();
        if(commande.equals("c"))
        {
            platform.register();
        }
        commande = scanner.nextLine();
        if(commande.equals("i"))
        {
            platform.login();
        }
    }
}