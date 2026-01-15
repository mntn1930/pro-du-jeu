import java.io.File;
import java.util.List;

import com.fasterxml.jackson.databind.ObjectMapper;

public class Main {

    public static void main(String[] args) {

        try {
            // Données à sauvegarder
            Etudiant e = new Etudiant(
                "Ali",
                List.of(12.5, 14.0, 9.5, 16.0)
            );

            // Création du mapper Jackson
            ObjectMapper mapper = new ObjectMapper();

            // Écriture dans un fichier JSON formaté
            mapper.writerWithDefaultPrettyPrinter()
                  .writeValue(new File("resultats.json"), e);

            System.out.println("Fichier JSON créé avec succès");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
