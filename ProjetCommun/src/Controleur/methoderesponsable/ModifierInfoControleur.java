package Controleur.methoderesponsable;

import javafx.fxml.FXML;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import ProjetCommun.DatabaseManager;
import ProjetCommun.Utilisateur;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ModifierInfoControleur {

    @FXML private TextField prenomField;
    @FXML private TextField nomField;
    @FXML private TextField emailField;
    @FXML private Label messageLabel;

    private Utilisateur utilisateur;

    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        prenomField.setText(utilisateur.getPrenom());
        nomField.setText(utilisateur.getNom());
        emailField.setText(utilisateur.getEmail());
    }

    @FXML
    private void modifierInfos() {
        String nouveauPrenom = prenomField.getText();
        String nouveauNom = nomField.getText();
        String nouvelEmail = emailField.getText();
       

        if (nouveauPrenom.isEmpty() || nouveauNom.isEmpty() || nouvelEmail.isEmpty()) {
            messageLabel.setText("Veuillez remplir tous les champs.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }

        String sql = "UPDATE utilisateur SET prenom = ?, nom = ?, email = ? WHERE email= ?  ";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nouveauPrenom);
            stmt.setString(2, nouveauNom);
            stmt.setString(3, nouvelEmail);
            stmt.setString(4, utilisateur.getEmail());

            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
                messageLabel.setText("Informations mises à jour avec succès.");
                messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            }
            else {
            	messageLabel.setText("Erreur lors de la mise à jour.");
            	 messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}