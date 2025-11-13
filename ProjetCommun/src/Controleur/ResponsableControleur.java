package Controleur;

import ProjetCommun.Seance;
import ProjetCommun.Utilisateur;
import ProjetCommun.DatabaseManager;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.stage.Modality;
import javafx.stage.Stage;
import javafx.util.Callback;

import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.List;

import Controleur.methoderesponsable.ModifierInfoControleur;
import Controleur.methoderesponsable.*;
public class ResponsableControleur {

    @FXML private TableView<Seance> tableSeances;
    @FXML private TableColumn<Seance, String> colCours;
    @FXML private TableColumn<Seance, String> colTitre;
    @FXML private TableColumn<Seance, String> colDate;
    @FXML private TableColumn<Seance, String> colHeure;
    @FXML private TableColumn<Seance, String> colContenu;
    @FXML private TableColumn<Seance, String> colValide;
    @FXML private TableColumn<Seance, Void> colAction;
    @FXML private Label messageLabel;
    @FXML private Utilisateur utilisateur;

    @FXML
    public void initialize() {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd/MM/yyyy");

        colCours.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getCours().getTitre()));
        colTitre.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getTitre()));
        colDate.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getDate().format(formatter)));
        colHeure.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getHeure()));
        colContenu.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().getContenu()));
        colValide.setCellValueFactory(cell -> new SimpleStringProperty(cell.getValue().isValide() ? "Oui" : "Non"));

        ajouterBoutonValidation();

        chargerSeances();
    }

    private void chargerSeances() {
        List<Seance> seances = DatabaseManager.getToutesLesSeances();
        tableSeances.setItems(FXCollections.observableArrayList(seances));
    }

    private void ajouterBoutonValidation() {
        colAction.setCellFactory(new Callback<>() {
            @Override
            public TableCell<Seance, Void> call(final TableColumn<Seance, Void> param) {
                return new TableCell<>() {
                    private final Button btn = new Button("Valider");

                    {
                        btn.setOnAction(event -> {
                            Seance seance = getTableView().getItems().get(getIndex());
                            if (!seance.isValide()) {
                                seance.setValide(true);
                                DatabaseManager.validerSeance(seance);
                                chargerSeances();
                                messageLabel.setText("Séance validée avec succès !");
                            }
                        });
                    }

                    @Override
                    protected void updateItem(Void item, boolean empty) {
                        super.updateItem(item, empty);
                        if (empty) {
                            setGraphic(null);
                        } else {
                            Seance seance = getTableView().getItems().get(getIndex());
                            btn.setDisable(seance.isValide());
                            setGraphic(btn);
                        }
                    }
                };
            }
        });
    }
    
    
    @FXML
    private void ValiderSeance() {
        Seance seance = tableSeances.getSelectionModel().getSelectedItem();
        if(seance == null) {
            messageLabel.setText("Veuillez sélectionner une séance.");
            return;
        }
        
        if(seance.isValide()) {
            messageLabel.setText("Cette séance est déjà validée.");
            return;
        }
       
        seance.setValide(true);
        DatabaseManager.validerSeance(seance);
        chargerSeances();
        messageLabel.setText("Séance validée avec succès !");
    }

    
    public void setUtilisateur(Utilisateur utilisateur) {
        this.utilisateur = utilisateur;
        chargerSeances();
    }
    
    
    
    @FXML
    private void ouvrirFenetreModifierInfos() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/methoderesponsable/modifierinfo.fxml"));
            Parent root = loader.load();
            ModifierInfoControleur controller = loader.getController();
            controller.setUtilisateur(utilisateur); 

            Stage stage = new Stage();
            stage.setTitle("Modifier mes informations");
            stage.setScene(new Scene(root,500,300));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void ouvrirFenetreModifierMotDePasse() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/methoderesponsable/modifiermotdepasse.fxml"));
            Parent root = loader.load();
            ModifierMotDePasseControleur controller = loader.getController();
            controller.setUtilisateur(utilisateur);

            Stage stage = new Stage();
            stage.setTitle("Changer le mot de passe");
            stage.setScene(new Scene(root,500,300));
            stage.initModality(Modality.APPLICATION_MODAL);
            stage.setResizable(false);
            stage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    @FXML
    private void seDeconnecter() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/Login.fxml"));
            Parent root = loader.load();
            Stage stage = (Stage) tableSeances.getScene().getWindow();
            stage.setScene(new Scene(root,stage.getWidth(),stage.getHeight()));
            stage.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
    
}