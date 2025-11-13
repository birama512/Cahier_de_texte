package ProjetCommun;

import java.time.LocalDate;

public class Seance {
	private int id;
	private String contenu;
    private LocalDate date;
    private boolean valide;
    private Cours cours;
    private String titre;
    private String heure;
	public Seance(String contenu, LocalDate date, boolean valide, Cours cours,String titre,String heure) {
		super();
		this.contenu = contenu;
		this.date = date;
		this.valide = valide;
		this.cours = cours;
		this.titre=titre;
		this.heure=heure;
	}
	public String getContenu() {
		return contenu;
	}
	public void setContenu(String contenu) {
		this.contenu = contenu;
	}
	public LocalDate getDate() {
		return date;
	}
	
	public String getHeure() {
		return heure;
	}
	public void setHeure(String heure) {
		this.heure = heure;
	}
	
	public String getTitre() {
		return titre;
	}
	public void setTitre(String titre) {
		this.titre = titre;
	}
	public void setDate(LocalDate date) {
		this.date = date;
	}
	public boolean isValide() {
		return valide;
	}
	public void setValide(boolean valide) {
		this.valide = valide;
	}
	public Cours getCours() {
		return cours;
	}
	public void setCours(Cours cours) {
		this.cours = cours;
	}
	public int getId() {
		return id;
	}
	public void setId(int id) {
		this.id = id;
	}
    
	

}
