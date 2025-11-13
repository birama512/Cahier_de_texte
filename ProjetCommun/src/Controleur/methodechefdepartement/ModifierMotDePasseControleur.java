package Controleur.methodechefdepartement;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import Controleur.LoginControleur;
import ProjetCommun.Chef_Departement;
import ProjetCommun.DatabaseManager;

public class ModifierMotDePasseControleur {

    @FXML private PasswordField ancienMotDePasseField;
    @FXML private PasswordField nouveauMotDePasseField;
    @FXML private PasswordField confirmationMotDePasseField;
    @FXML private Label messageLabel;
    @FXML private Chef_Departement utilisateur;

    @FXML
    private void ModifierMotDePasse() {
        String ancien = ancienMotDePasseField.getText();
        String nouveau = nouveauMotDePasseField.getText();
        String confirmation = confirmationMotDePasseField.getText();

        if (ancien.isEmpty() || nouveau.isEmpty() || confirmation.isEmpty()) {
            messageLabel.setText("Veuillez remplir tous les champs.");
            return;
        }

        if (!nouveau.equals(confirmation)) {
            messageLabel.setText("Le nouveau mot de passe ne correspond pas à la confirmation.");
            return;
        }

        int userId = LoginControleur.userId;

        if (!DatabaseManager.verifierAncienMotDePasse(userId, ancien)) {
            messageLabel.setText("Ancien mot de passe incorrect.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }

        boolean succes = DatabaseManager.mettreAJourMotDePasse(userId, nouveau);
        if (succes) {
        	messageLabel.setText("mot de passe reinitialiser avec suctes!");
            ancienMotDePasseField.clear();
            nouveauMotDePasseField.clear();
            confirmationMotDePasseField.clear();
        } else {
            messageLabel.setText("Une erreur est survenue lors de la mise à jour.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        }
    }
    
    public void setUtilisateur(Chef_Departement utilisateur) {
        this.utilisateur = utilisateur;
    }
    
}
