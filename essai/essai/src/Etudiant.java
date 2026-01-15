import java.util.List;
import com.fasterxml.jackson.annotation.JsonProperty;

public class Etudiant {

    private String nom;
    private List<Double> notes;

    public Etudiant(String nom, List<Double> notes) {
        this.nom = nom;
        this.notes = notes;
    }

    // getters (obligatoires pour Jackson)
    public String getNom() {
        return nom;
    }

    public List<Double> getNotes() {
        return notes;
    }

    // champ calculé (non stocké)
    @JsonProperty("moyenne")
    public double calculerMoyenne() {
        return notes.stream()
                     .mapToDouble(Double::doubleValue)
                     .average()
                     .orElse(0.0);
    }

    @JsonProperty("admis")
    public boolean estAdmis() {
        return calculerMoyenne() >= 10.0;
    }
}
