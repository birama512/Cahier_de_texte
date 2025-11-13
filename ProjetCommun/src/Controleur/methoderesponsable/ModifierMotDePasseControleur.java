package Controleur.methoderesponsable;


import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import ProjetCommun.DatabaseManager;
import ProjetCommun.Utilisateur;

public class ModifierMotDePasseControleur {

    @FXML private PasswordField ancienMotDePasseField;
    @FXML private PasswordField nouveauMotDePasseField;
    @FXML private PasswordField confirmationMotDePasseField;
    @FXML private Label messageLabel;

    private Utilisateur utilisateur;

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
    }

    @FXML
    private void ModifierMotDePasse() {
        String ancien = ancienMotDePasseField.getText();
        String nouveau = nouveauMotDePasseField.getText();
        String confirmation = confirmationMotDePasseField.getText();

        if (ancien.isEmpty() || nouveau.isEmpty() || confirmation.isEmpty()) {
            messageLabel.setText("Veuillez remplir tous les champs.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }

        if (!nouveau.equals(confirmation)) {
            messageLabel.setText("Le nouveau mot de passe ne correspond pas à la confirmation.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }

        if (!DatabaseManager.verifierAncienMotDePasse(utilisateur.getId(), ancien)) {
            messageLabel.setText("Ancien mot de passe incorrect.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }

        boolean succes = DatabaseManager.mettreAJourMotDePasse(utilisateur.getId(), nouveau);
        if (succes) {
            messageLabel.setText("Mot de passe mis à jour avec succès.");
            messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            ancienMotDePasseField.clear();
            nouveauMotDePasseField.clear();
            confirmationMotDePasseField.clear();
        } else {
            messageLabel.setText("Erreur lors de la mise à jour du mot de passe.");
        }
    }
}
