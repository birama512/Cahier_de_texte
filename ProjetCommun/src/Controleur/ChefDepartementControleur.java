package Controleur;

import java.io.IOException;
import ProjetCommun.Chef_Departement;
import ProjetCommun.GenererPdf;
import ProjetCommun.Utilisateur;
import javafx.fxml.FXML;
import javafx.scene.layout.StackPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.fxml.FXMLLoader;
import Controleur.methodechefdepartement.ModifierInfosControleur;
import Controleur.methodechefdepartement.ModifierMotDePasseControleur;

public class ChefDepartementControleur {

    @FXML
    private StackPane contenuCentre;
	@FXML private Chef_Departement utilisateur;
    @FXML
    public void initialize(){
        try {
            Parent pageBienvenue = FXMLLoader.load(getClass().getResource("/fxml/methodechefdepartement/Bienvenue.fxml"));
            contenuCentre.getChildren().setAll(pageBienvenue);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private void chargerVue(String cheminFXML) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource(cheminFXML));
            contenuCentre.getChildren().setAll(root);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public void setUtilisateur(Utilisateur utilisateur) {
        if (utilisateur instanceof Chef_Departement) {
            this.utilisateur = (Chef_Departement) utilisateur;
        } 
    }
    @FXML
    private void AjouterUtilisateur() {
        chargerVue("/fxml/methodechefdepartement/ajouterutilisateur.fxml");
    }


    @FXML
    private void AssignerCours() {
        chargerVue("/fxml/methodechefdepartement/assignercours.fxml");
    }

    @FXML
    private void GenererFiche() {
    	GenererPdf.genererFichePedagogiquePdf();
    }
    @FXML
    private void voirFiche() {
    	chargerVue("/fxml/methodechefdepartement/voirfiche.fxml");
    }
    @FXML
    private void AllerAccueil() {
    	chargerVue("/fxml/methodechefdepartement/Bienvenue.fxml");
    }
    
    @FXML
    private void ModifierInfos() {
    	try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/methodechefdepartement/modifierinfos.fxml"));
            Parent root = loader.load();
            ModifierInfosControleur controller = loader.getController();
            controller.setUtilisateur(utilisateur);

            Stage stage = new Stage();
            stage.setTitle("Modifier mes informations");
            stage.setScene(new Scene(root, 500, 300));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void ChangerMotDePasse() {
    	try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/methodechefdepartement/modifiermotdepasse.fxml"));
            Parent root = loader.load();
            ModifierMotDePasseControleur controller = loader.getController();
            controller.setUtilisateur(utilisateur);
            Stage stage = new Stage();
            stage.setTitle("Changer mot de passe");
            stage.setScene(new Scene(root, 500, 300));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    	
    }
    @FXML
    private void SeDeconnecter() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            Parent root = loader.load();

            Stage stage = (Stage) contenuCentre.getScene().getWindow();
            stage.setScene(new Scene(root, stage.getWidth(), stage.getHeight()));
            stage.setTitle("Connexion - Cahier de texte");
            stage.centerOnScreen();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    
    
    public void initialiserVue() {
        try {
            Parent pageBienvenue = FXMLLoader.load(getClass().getResource("/fxml/methodechefdepartement/Bienvenue.fxml"));
            contenuCentre.getChildren().setAll(pageBienvenue);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}
