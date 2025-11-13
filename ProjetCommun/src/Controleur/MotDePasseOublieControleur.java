package Controleur;

import java.io.IOException;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Properties;

import ProjetCommun.DatabaseManager;
import jakarta.mail.Authenticator;
import jakarta.mail.Message;
import jakarta.mail.MessagingException;
import jakarta.mail.PasswordAuthentication;
import jakarta.mail.Session;
import jakarta.mail.Transport;
import jakarta.mail.internet.InternetAddress;
import jakarta.mail.internet.MimeMessage;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;

public class MotDePasseOublieControleur{
	    @FXML private TextField emailField;
	    @FXML private Button resetPasswordButton;
	    @FXML private Label messageLabel;
	    @FXML private AnchorPane pass;

	    public void initialize() {
	        resetPasswordButton.setOnAction(event -> resetPassword());
	        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Fleche.fxml"));
	        try {
	            HBox flecheBox = loader.load();
	            FlecheControleur flecheControleur = loader.getController();
	       
	            flecheControleur.setMotDePasseOublieControleur(this);

	            pass.getChildren().add(flecheBox);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	       
	    }

	    private void resetPassword() {
	        String email = emailField.getText().trim();

	        if (email.isEmpty()) {
	            messageLabel.setText("Veuillez entrer votre adresse email.");
	            return;
	        }
	        try (Connection conn = DatabaseManager.getConnection()) {
	            String sql = "SELECT motDePasse FROM utilisateur WHERE email = ?";
	            PreparedStatement stmt = conn.prepareStatement(sql);
	            stmt.setString(1, email);
	            ResultSet rs = stmt.executeQuery();

	            if (rs.next()) {
	                String motDePasse = rs.getString("motDePasse");
	                envoyerEmail(email, motDePasse); 
	                messageLabel.setText("Un email de réinitialisation a été envoyé.");
	                messageLabel.setStyle("-fx-text-fill: green;");
	            } else {
	                messageLabel.setText("Adresse email introuvable.");
	                messageLabel.setStyle("-fx-text-fill: red;");
	            }

	        } catch (SQLException e) {
	            messageLabel.setText("Erreur de connexion.");
	            e.printStackTrace();
	        }
	       
	    }
	    public void pageprecedante() {
            try {
                FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
                Parent root = loader.load();
                Stage stage = (Stage) emailField.getScene().getWindow();
                stage.setScene(new Scene(root, stage.getWidth(), stage.getHeight()));
                stage.setTitle("Cahier de texte");
                stage.centerOnScreen();
            } catch (IOException e) {
                e.printStackTrace();
            }
       }

        public void pagesuivante() {
        	resetPassword();
        }

        public void envoyerEmail(String destinataire, String motDePasse) {
            final String expediteur = "biramalaminesow@gmail.com";
            final String motDePasseExpediteur = "abgf nzna gmdo crpl"; // Mot de passe d’application Gmail

            // Propriétés de la connexion SMTP
            Properties props = new Properties();
            props.put("mail.smtp.auth", "true");
            props.put("mail.smtp.starttls.enable", "true");
            props.put("mail.smtp.host", "smtp.gmail.com");
            props.put("mail.smtp.port", "587");
            props.put("mail.smtp.ssl.trust", "smtp.gmail.com");

            // Authentification
            Session session = Session.getInstance(props, new Authenticator() {
                @Override
                protected PasswordAuthentication getPasswordAuthentication() {
                    return new PasswordAuthentication(expediteur, motDePasseExpediteur);
                }
            });

            try {
                Message message = new MimeMessage(session);
                message.setFrom(new InternetAddress(expediteur));
                message.setRecipients(Message.RecipientType.TO, InternetAddress.parse(destinataire));
                message.setSubject("Réinitialisation de mot de passe");
                message.setText("Bonjour, Votre mot de passe est : " + motDePasse + " Merci.");
                Transport.send(message);
            } catch (MessagingException e) {
                e.printStackTrace();
            }
        }

	}

