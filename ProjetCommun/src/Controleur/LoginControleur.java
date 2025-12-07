package Controleur;

import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.CheckBox;
import javafx.scene.control.Hyperlink;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.Background;
import javafx.scene.layout.BackgroundImage;
import javafx.scene.layout.BackgroundPosition;
import javafx.scene.layout.BackgroundRepeat;
import javafx.scene.layout.BackgroundSize;
import javafx.scene.layout.HBox;
import javafx.scene.shape.Circle;
import javafx.stage.Stage;
import ProjetCommun.Utilisateur;
import ProjetCommun.DatabaseManager;

import java.io.IOException;
import java.util.prefs.Preferences;

public class LoginControleur{ 
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private Button ConnectionButton;
    @FXML private Label errorLabel;
    @FXML private Button motDePasseOublieButton;
    @FXML private Hyperlink creerCompteButton;
    @FXML private AnchorPane root;
    @FXML private CheckBox rememberMeCheckBox;
    private Preferences preferences=Preferences.userNodeForPackage(LoginControleur.class);
    public static int userId = -1;


    String fichierFXML = "";
    public void pageprecedante() {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
        try {
            AnchorPane root = loader.load();
            Stage stage = (Stage) ConnectionButton.getScene().getWindow();
            double currentWidth = stage.getWidth();
            double currentHeight = stage.getHeight();
            stage.setScene(new Scene(root, currentWidth,currentHeight));
            stage.setTitle("Cahier de texte");
            stage.centerOnScreen();
            Image Img = new Image(getClass().getResource("/images/logo_ut.jpg").toExternalForm());
            Image backgroundImage = new Image(getClass().getResource("/images/jardin.jpg").toExternalForm());
            ImageView imageView = new ImageView(Img);
            imageView.setFitWidth(150);
            imageView.setFitHeight(150);
            Circle circle = new Circle(75, 75, 75);  // Le rayon du cercle est de 75px 
            imageView.setClip(circle);
            imageView.setLayoutX(1125);
            imageView.setLayoutY(5);
            root.getChildren().add(imageView);
            BackgroundSize backgroundSize = new BackgroundSize(
                    BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true);
            BackgroundImage bgImage = new BackgroundImage(
                    backgroundImage,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundRepeat.NO_REPEAT,
                    BackgroundPosition.CENTER,
                    backgroundSize
            );
            root.setBackground(new Background(bgImage));
        } catch (IOException e) {
            e.printStackTrace();
        }    }

    public void pagesuivante() {
        verifierConnexion();
        }

    public void initialize() {
        ConnectionButton.setOnAction(event -> verifierConnexion());
        creerCompteButton.setOnAction(event->creerCompte());
        motDePasseOublieButton.setOnAction(event -> motDePasseOublie());
        emailField.prefWidthProperty().bind(root.widthProperty().multiply(0.25));
        passwordField.prefWidthProperty().bind(root.widthProperty().multiply(0.25));
        
        String savedEmail = preferences.get("savedEmail", "");
        String savedPassword = preferences.get("savedPassword", "");
        if (savedPassword != null) {
            passwordField.setText(savedPassword);
        }
        if (!savedEmail.isEmpty()) {
            emailField.setText(savedEmail);
            rememberMeCheckBox.setSelected(true);
        }
        Image Img = new Image(getClass().getResource("/images/logo_ut.jpg").toExternalForm());
        Image backgroundImage = new Image(getClass().getResource("/images/jardin.jpg").toExternalForm());
        ImageView imageView = new ImageView(Img);
        imageView.setFitWidth(150);
        imageView.setFitHeight(150);
        Circle circle = new Circle(75, 75, 75);  // Le rayon du cercle est de 75px 
        imageView.setClip(circle);
        imageView.setLayoutX(1125);
        imageView.setLayoutY(5);
        root.getChildren().add(imageView);
        BackgroundSize backgroundSize = new BackgroundSize(
                BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true);
        BackgroundImage bgImage = new BackgroundImage(
                backgroundImage,
                BackgroundRepeat.NO_REPEAT,
                BackgroundRepeat.NO_REPEAT,
                BackgroundPosition.CENTER,
                backgroundSize
        );
        root.setBackground(new Background(bgImage));
        
        ConnectionButton.setOnAction(event -> Login());
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Fleche.fxml"));
        try {
            HBox flecheBox = loader.load();
            FlecheControleur flecheControleur = loader.getController();
            flecheControleur.setLoginControleur(this);
            root.getChildren().add(flecheBox);
            
        } catch (IOException e) {
            e.printStackTrace();
        }
        
    }
    @FXML
    private void Login() {
        String email = emailField.getText();
        String password=passwordField.getText();
        if (rememberMeCheckBox.isSelected()) {
            preferences.put("savedEmail", email);
            preferences.put("savedPassword", password);
        } else {
            preferences.remove("savedEmail");
            preferences.remove("savedPassword");

        }
        Utilisateur utilisateur = DatabaseManager.verifierUtilisateur(email, password);
        if (utilisateur != null) {
        	userId = utilisateur.getIdentifiant(); 
            chargerVue(utilisateur);
        } else {
            errorLabel.setText("Email ou mot de passe incorrect.");
        }
     
    }
    
  
    @FXML
    private void verifierConnexion() {
        String email = emailField.getText().trim();
        String password = passwordField.getText().trim();

        if (email.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Veuillez remplir tous les champs !");
            return;
        }

        Utilisateur utilisateur = DatabaseManager.verifierUtilisateur(email, password);
        if (utilisateur != null) {
            chargerVue(utilisateur);
        } else {
            errorLabel.setText("Email ou mot de passe incorrect.");
            return;
        }
    }
    @FXML
    private void creerCompte() {
    	try {
    		FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/creerCompte.fxml"));
    		Parent root=loader.load();
    		Stage stage = (Stage) errorLabel.getScene().getWindow();
            stage.setScene(new Scene(root,1500,1000));
            stage.setTitle("Créer un compte");
            stage.centerOnScreen();
            stage.show();
    	}catch (IOException e) {
    		e.printStackTrace();
    		errorLabel.setText("Erreur lors du chargement de la page de création de compte");
    	}
    }
    private void motDePasseOublie() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/MotDePasseOublie.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) errorLabel.getScene().getWindow();
            stage.setScene(new Scene(root,1500,1000));
            stage.setTitle("Réinitialiser le mot de passe");
            stage.centerOnScreen();
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Erreur lors du chargement de la page de réinitialisation du mot de passe.");
        }
    }
    
   

    private void chargerVue(Utilisateur utilisateur) {
        
        switch (utilisateur.getRole().toLowerCase()) {
            case "enseignant":
                fichierFXML = "/fxml/Enseignant.fxml";
                break;
            case "chef_departement":
                fichierFXML = "/fxml/ChefDepartement.fxml";
                break;
            case "responsable":
                fichierFXML = "/fxml/Responsable.fxml";
                break;
            default:
                errorLabel.setText("Rôle inconnu !");
                return;
        }

        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource(fichierFXML));
            Parent root = loader.load();

            Object controller = loader.getController();
            if (controller instanceof EnseignantControleur) {
                ((EnseignantControleur) controller).setUtilisateur(utilisateur);
            } else if (controller instanceof ResponsableControleur) {
                ((ResponsableControleur) controller).setUtilisateur(utilisateur);
            } else if (controller instanceof ChefDepartementControleur) {
                ((ChefDepartementControleur) controller).setUtilisateur(utilisateur);
                ((ChefDepartementControleur) controller).initialiserVue();
            }

            Stage stage = (Stage) ConnectionButton.getScene().getWindow();
            double currentWidth = stage.getWidth();
            double currentHeight = stage.getHeight();
            stage.setScene(new Scene(root, currentWidth, currentHeight));
            stage.setTitle("Tableau de Bord - " + utilisateur.getRole().toUpperCase());
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
            errorLabel.setText("Erreur lors du chargement de la vue !");
        }
    }
	
	
}
