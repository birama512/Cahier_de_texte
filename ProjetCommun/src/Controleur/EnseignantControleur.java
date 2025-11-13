package Controleur;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import ProjetCommun.Cours;
import ProjetCommun.DatabaseManager;
import ProjetCommun.Seance;
import ProjetCommun.Utilisateur;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.List;
import java.util.ResourceBundle;

import Controleur.methodeenseignant.ModifierInfosControleur;
import Controleur.methodeenseignant.ModifierMotDePasseControleur;

public class EnseignantControleur implements Initializable {

    @FXML private TableView<Cours> tableCours;
    @FXML private TableColumn<Cours, String> colTitre;
    @FXML private TableColumn<Cours, String> colDescription;
    @FXML private TableColumn<Seance, String> colCoursSeance;
    @FXML private TextField titreSeanceField;
    @FXML private TextArea contenuSeanceArea;
    @FXML private TextField heureSeanceField;
    @FXML private Label messageLabel;
    @FXML private DatePicker dateSeancePicker;
    @FXML private TableView<Seance> tableSeances;
    @FXML private TableColumn<Seance, String> colTitreSeance;
    @FXML private TableColumn<Seance, String> colDateSeance;
    @FXML private TableColumn<Seance, String> colHeureSeance;
    @FXML private TableColumn<Seance, String> colContenuSeance;
    @FXML private TableColumn<Seance, Boolean> colValideSeance;

    private Utilisateur utilisateur;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        
        // Définir les cellules pour les colonnes
        colTitre.setCellValueFactory(cellData -> cellData.getValue().titreProperty());
        colDescription.setCellValueFactory(cellData -> cellData.getValue().descriptionProperty());
        colCoursSeance.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCours().getTitre()));
        colTitreSeance.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTitre()));
        
        // Formater la date dans les séances
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");
        colDateSeance.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getDate().format(formatter)));
        colHeureSeance.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getHeure()));
        colContenuSeance.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getContenu()));
        colValideSeance.setCellValueFactory(cell -> new javafx.beans.property.SimpleBooleanProperty(cell.getValue().isValide()));
        
        // Cellule pour la validation des séances (Oui/Non)
        colValideSeance.setCellFactory(column -> new TableCell<Seance, Boolean>() {
            @Override
            protected void updateItem(Boolean valide, boolean empty) {
                super.updateItem(valide, empty);
                if (empty || valide == null) {
                    setText(null);
                } else {
                    setText(valide ? "Oui" : "Non");
                }
            }
        });
    }

    // Méthode pour définir l'utilisateur connecté
    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        if (utilisateur != null && utilisateur.getId() > 0) {
            chargerCours();
            chargerSeances();
        }
    }

    // Méthode pour charger les cours de l'enseignant
    private void chargerCours() {
        int idEnseignant = utilisateur.getId();  
        List<Cours> cours = DatabaseManager.getCoursParEnseignant(idEnseignant);  // Récupérer les cours associés à cet ID
        tableCours.setItems(FXCollections.observableArrayList(cours));  // Afficher les cours dans la TableView
    }

  
    private void chargerSeances() {
        if (utilisateur != null) {
            List<Seance> seances = DatabaseManager.getSeancesParEnseignant(utilisateur.getId());  // Récupérer les séances associées à l'ID de l'enseignant
            if (seances != null) {
                tableSeances.setItems(FXCollections.observableArrayList(seances));  // Afficher les séances dans la TableView
            } else {
                tableSeances.setItems(FXCollections.observableArrayList());
            }
        }
    }

    @FXML
    private void AjouterSeance() {
        String titre = titreSeanceField.getText();
        Cours coursSelectionne = tableCours.getSelectionModel().getSelectedItem();
        String contenu = contenuSeanceArea.getText();
        String heure = heureSeanceField.getText();
        LocalDate date = dateSeancePicker.getValue();
        
        if (date == null) {
            messageLabel.setText("Veuillez sélectionner une date.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }

        if (titre.isEmpty() || coursSelectionne == null || contenu.isEmpty() || heure.isEmpty()) {
            messageLabel.setText("Veuillez remplir le contenu, l'heure et sélectionner un cours.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }

        Seance seance = new Seance(contenu, date, false, coursSelectionne, titre, heure);
        boolean success = DatabaseManager.ajouterSeance(seance);

        if (success) {
            messageLabel.setText("Séance ajoutée avec succès");
            messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            contenuSeanceArea.clear();
            heureSeanceField.clear();
            titreSeanceField.clear();
            dateSeancePicker.setValue(null);
            chargerSeances();
        } else {
            messageLabel.setText("Ajout de la séance échoué");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        }
    }
    
    
    @FXML
    private void SupprimerSeance() {
        Seance seanceSelectionnee = tableSeances.getSelectionModel().getSelectedItem();
        if (seanceSelectionnee != null) {
            boolean success = DatabaseManager.supprimerSeance(seanceSelectionnee.getId());
            if (success) {
                tableSeances.getItems().remove(seanceSelectionnee);
                messageLabel.setText("Séance supprimée avec succès.");
                messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            } else {
                messageLabel.setText("Échec de la suppression.");
                messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            }
        } else {
            messageLabel.setText("Veuillez sélectionner une séance à supprimer.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        }
    }


    @FXML
    private void ModifierInfos() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/methodeenseignant/modifierinfos.fxml"));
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
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/methodeenseignant/modifiermotdepasse.fxml"));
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
            Stage stage = (Stage) tableCours.getScene().getWindow();
            stage.setScene(new Scene(root, stage.getWidth(), stage.getHeight()));
            stage.setTitle("Connexion");
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
