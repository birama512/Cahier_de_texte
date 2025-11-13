package ProjetCommun;

public class Utilisateur {
	private int id;
	private String prenom,nom;
	private String email;
	private int identifiant;
	private String motDePasse;
	private String role;
	public Utilisateur(String prenom, String nom, String email, int id, String motDePasse, String role) {
	    super();
	    this.prenom = prenom;
	    this.nom = nom;
	    this.email = email;
	    this.id = id;
	    this.motDePasse = motDePasse;
	    this.role = role;
	}
	public Utilisateur() {
        this.prenom = "";
        this.nom = "";
        this.email = "";
        this.motDePasse = "";
        this.role = "";
    }
	public String getPrenom() {
		return prenom;
	}
	public void setPrenom(String prenom) {
		this.prenom = prenom;
	}
	public String getNom() {
		return nom;
	}
	public void setNom(String nom) {
		this.nom = nom;
	}
	public String getEmail() {
		return email;
	}
	public void setEmail(String email) {
		this.email = email;
	}
	public int getIdentifiant() {
		return identifiant;
	}
	public void setIdentifiant(int identifiant) {
		this.identifiant = identifiant;
	}
	public String getMotDePasse() {
		return motDePasse;
	}
	public void setMotDePasse(String motDePasse) {
		this.motDePasse = motDePasse;
	}
	public String getRole() {
		return role;
	}
	public void setRole(String role) {
		this.role = role;
	}
	  public int getId() {
	        return id;
	    }
	  
	
	 public void setId(int id) {
		this.id = id;
	}

	@Override
	    public String toString() {
	        return prenom + " " + nom; 
	    }


	
	

}
