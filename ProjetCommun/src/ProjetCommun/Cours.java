package ProjetCommun;

import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

import java.util.ArrayList;
import java.util.List;

public class Cours {
    private int id;
    private StringProperty titre;
    private StringProperty description;
    private Enseignant enseignant;
    private List<Seance> seances;

    public Cours(int id, String titre, String description, Enseignant enseignant) {
        this.id = id;
        this.titre = new SimpleStringProperty(titre);
        this.description = new SimpleStringProperty(description);
        this.enseignant = enseignant;
        this.seances = new ArrayList<>();
    }

    public Cours(String titre, String description, Enseignant enseignant) {
        this.titre = new SimpleStringProperty(titre);
        this.description = new SimpleStringProperty(description);
        this.enseignant = enseignant;
        this.seances = new ArrayList<>();
    }

  
    public String getTitre() {
        return titre.get();
    }

    public void setTitre(String titre) {
        this.titre.set(titre);
    }

    public StringProperty titreProperty() {
        return titre;
    }

    // ✅ description observable
    public String getDescription() {
        return description.get();
    }

    public void setDescription(String description) {
        this.description.set(description);
    }

    public StringProperty descriptionProperty() {
        return description;
    }

    // ✅ id
    public int getId() {
        return id;
    }

    public void setId(int id) {
        this.id = id;
    }

    // Enseignant et séances inchangés
    public Enseignant getEnseignant() {
        return enseignant;
    }

    public void setEnseignant(Enseignant enseignant) {
        this.enseignant = enseignant;
    }

    public List<Seance> getSeances() {
        return seances;
    }

    public void setSeances(List<Seance> seances) {
        this.seances = seances;
    }

    public void ajouterSeance(Seance seance) {
        if (!seances.contains(seance)) {
            seances.add(seance);
        }
    }

    public String afficherCours() {
        return "Titre: " + getTitre() + "\nDescription: " + getDescription() +
               "\nEnseignant: " + enseignant.getPrenom() + " " + enseignant.getNom();
    }
}
