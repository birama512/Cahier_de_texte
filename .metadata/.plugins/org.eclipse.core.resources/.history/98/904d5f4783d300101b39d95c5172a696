package Controleur;
import java.io.IOException;
import ProjetCommun.DatabaseManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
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
public class CreerCompteControleur {
	    @FXML private TextField nomField;
	    @FXML private TextField prenomField;
	    @FXML private TextField emailField;
	    @FXML private ComboBox<String> roleCombo;
	    @FXML private PasswordField passwordField;
	    @FXML private PasswordField confirmPasswordField;
	    @FXML private Button inscriptionButton;
	    @FXML private Label errorLabel;
	    @FXML private Hyperlink retourConnexionLink;
	    @FXML private AnchorPane root;

	    
	    public void pageprecedante() {
	    	try {
	            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
	            AnchorPane root = loader.load();

	            Stage stage = (Stage) inscriptionButton.getScene().getWindow();
	            stage.setScene(new Scene(root, stage.getWidth(), stage.getHeight()));
	            stage.setTitle("Cahier de texte");
		        } catch (IOException e) {
		            e.printStackTrace();
		        }
	        }

	    public void pagesuivante() {
	        creerCompte();
	        }
	    

	    @FXML
	    public void initialize() {

	        inscriptionButton.setOnAction(e -> creerCompte());
	        retourConnexionLink.setOnAction(e -> retournerConnexion());
	        roleCombo.getItems().addAll("enseignant","responsable","chef_departement");
	        try {
	            Image logo = new Image(getClass().getResource("/images/logo_ut.jpg").toExternalForm());
	            Image background = new Image(getClass().getResource("/images/jardin.jpg").toExternalForm());

	            ImageView logoView = new ImageView(logo);
	            logoView.setFitWidth(150);
	            logoView.setFitHeight(150);
	            Circle clip = new Circle(75, 75, 75);
	            logoView.setClip(clip);
	            logoView.setLayoutX(1125);
	            logoView.setLayoutY(5);
	            root.getChildren().add(logoView);

	            BackgroundSize bgSize = new BackgroundSize(BackgroundSize.AUTO, BackgroundSize.AUTO, false, false, true, true);
	            BackgroundImage bgImage = new BackgroundImage(background, BackgroundRepeat.NO_REPEAT,
	                    BackgroundRepeat.NO_REPEAT, BackgroundPosition.CENTER, bgSize);
	            root.setBackground(new Background(bgImage));
	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	        
	        try {
	            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Fleche.fxml"));
	            HBox flecheBox = loader.load();
	            FlecheControleur flecheControleur = loader.getController();
	            flecheControleur.setCreerCompteControleur(this);
	            root.getChildren().add(flecheBox);
	        } catch (IOException e) {
	            e.printStackTrace();
	        }
	    }

	    private void creerCompte() {
	    	String prenom=prenomField.getText();
	        String nom = nomField.getText();
	        String email = emailField.getText();
	        String role=roleCombo.getValue();
	        String mdp = passwordField.getText();
	        String confirm = confirmPasswordField.getText();

	        if (prenom.isEmpty() || role==null || nom.isEmpty() || email.isEmpty() || mdp.isEmpty() || confirm.isEmpty()) {
	            errorLabel.setText("Veuillez remplir tous les champs.");
	            return;
	        }

	        if (!mdp.equals(confirm)) {
	            errorLabel.setText("Les mots de passe ne correspondent pas.");
	            return;
	        }

	        boolean ok = DatabaseManager.creerCompte(prenom,nom,email,mdp,role);
	        if (ok) {
	        	 errorLabel.setText("Compte créé avec succès !");
	        	 errorLabel.setStyle("-fx-text-fill: green;");
	        	 prenomField.clear();
	             nomField.clear();
	             emailField.clear();
	             roleCombo.getSelectionModel().clearSelection();
	             passwordField.clear();
	             confirmPasswordField.clear();
	        }
	        else {
	        	errorLabel.setText("Erreur lors de la creation du compte");
	        }
	    }

	    private void retournerConnexion() {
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
	}

