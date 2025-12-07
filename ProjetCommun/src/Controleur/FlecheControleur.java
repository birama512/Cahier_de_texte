package Controleur;

import javafx.fxml.FXML;
import javafx.scene.control.Button;

import javafx.event.ActionEvent;


public class FlecheControleur {

    @FXML private Button backButton;
    @FXML private Button nextButton;

    private LoginControleur loginControleur;
    private CreerCompteControleur creerCompteControleur;
    private MotDePasseOublieControleur motDePasseOublieControleur;
    public void setMotDePasseOublieControleur(MotDePasseOublieControleur motDePasseOublieControleur) {
        this.motDePasseOublieControleur = motDePasseOublieControleur;
    }
    public void setCreerCompteControleur(CreerCompteControleur creerCompteControleur) {
        this.creerCompteControleur = creerCompteControleur;
    }
    public void setLoginControleur(LoginControleur loginControleur) {
        this.loginControleur = loginControleur;
    }
    @FXML
    public void initialize(){
        backButton.setOnAction(this::Back);
        nextButton.setOnAction(this::Next);
    }

    private void Back(ActionEvent event) {
        if (loginControleur != null) {
            loginControleur.pageprecedante();  
        }else if(motDePasseOublieControleur != null){
        	motDePasseOublieControleur.pageprecedante();
        }else if(creerCompteControleur !=null) {
        	creerCompteControleur.pageprecedante();
        }
    }

    private void Next(ActionEvent event) {
        if (loginControleur != null) {
            loginControleur.pagesuivante(); 
        }else if (motDePasseOublieControleur != null) {
        	motDePasseOublieControleur.pagesuivante();
        }else if(creerCompteControleur !=null) {
        	creerCompteControleur.pagesuivante();
        }
    }
}
