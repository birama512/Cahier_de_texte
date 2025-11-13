package ProjetCommun;

import java.util.ArrayList;
import java.util.List;

public class Enseignant extends Utilisateur {
    private List<Cours> cours;
    private List<Seance> seances;

    public Enseignant(String prenom, String nom, String email, int identifiant, String motDePasse) {
        super(prenom, nom, email, identifiant, motDePasse,"enseignant");
        this.cours = new ArrayList<>();
        this.seances = new ArrayList<>();
    } 
    public Enseignant() {
        super();
        this.cours = new ArrayList<>();
        this.seances = new ArrayList<>();
    }
    public void ajouterSeance(Seance seance) {
        if (!seances.contains(seance)) {
            seances.add(seance);
        }
    }
    public void ajouterCours(Cours cours) {
        this.cours.add(cours);
    }
    public List<Cours> getCours() {
        return cours;
    }
    public List<Seance> getSeances() {
        return seances;
    }
   
}
