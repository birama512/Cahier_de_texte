package ProjetCommun;

import java.util.ArrayList;
import java.util.List;

public class Chef_Departement extends Utilisateur {
	private List<Enseignant> enseignants;
    private List<Responsable> responsables;
    

    public Chef_Departement(String prenom, String nom, String email, int identifiant, String motDePasse, String role) {
		super(prenom, nom, email, identifiant, motDePasse, role);
		this.enseignants = new ArrayList<>();
	    this.responsables = new ArrayList<>();
	}

	public void ajouterEnseignant(Enseignant enseignant) {
        enseignants.add(enseignant);
    }

    public void ajouterResponsable(Responsable responsable) {
        responsables.add(responsable);
    }

    public void assignerCours(Enseignant enseignant, Cours cours) {
        enseignant.ajouterCours(cours);
    }


}
