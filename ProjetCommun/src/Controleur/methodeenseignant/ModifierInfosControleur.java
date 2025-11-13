package Controleur.methodeenseignant;


import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import ProjetCommun.DatabaseManager;
import ProjetCommun.Utilisateur;
import javafx.scene.control.Label;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.SQLException;

public class ModifierInfosControleur {

    @FXML private TextField prenomField;
    @FXML private TextField nomField;
    @FXML private TextField emailField;
    @FXML private Label messageLabel;
    private Utilisateur utilisateur;
    
    @FXML
    private void modifierInfos() {
        String nouveauPrenom = prenomField.getText();
        String nouveauNom = nomField.getText();
        String nouvelEmail = emailField.getText();
        if (nouveauPrenom.isEmpty() || nouveauNom.isEmpty() || nouvelEmail.isEmpty()) {
        	 messageLabel.setText("Veuillez remplir tous les champs");
             messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }

        int userId = utilisateur.getId();

        String sql = "UPDATE utilisateur SET prenom = ?, nom = ?, email = ? WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {

            stmt.setString(1, nouveauPrenom);
            stmt.setString(2, nouveauNom);
            stmt.setString(3, nouvelEmail);
            stmt.setInt(4, userId);

          
            int rowsAffected = stmt.executeUpdate();

            if (rowsAffected > 0) {
            	 messageLabel.setText("Vos informations ont été mise á jour avec succes");
                 messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                 prenomField.clear();
                 nomField.clear();
                 emailField.clear();
                
            } 

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        prenomField.setText(utilisateur.getPrenom());
        nomField.setText(utilisateur.getNom());
        emailField.setText(utilisateur.getEmail());
    }
    
}
