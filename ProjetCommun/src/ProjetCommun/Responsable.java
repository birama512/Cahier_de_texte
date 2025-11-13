package ProjetCommun;

public class Responsable extends Utilisateur {
	    public Responsable(String prenom, String nom, String email, int identifiant, String motDePasse, String role) {
		super(prenom, nom, email, identifiant, motDePasse, role);
	}
	    public void validerSeance(Seance seance) {
	        if (!seance.isValide()) {
	            seance.setValide(true);
	        } 
	    }

}
