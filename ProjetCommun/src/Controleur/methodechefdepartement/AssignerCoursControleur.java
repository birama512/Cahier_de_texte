package Controleur.methodechefdepartement;

import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.TableCell;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.scene.control.cell.PropertyValueFactory;
import ProjetCommun.Enseignant;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ProjetCommun.Cours;
import ProjetCommun.DatabaseManager;

public class AssignerCoursControleur {

    @FXML private ComboBox<Enseignant> enseignantComboBox;
    @FXML private TextField titreCoursField;
    @FXML private TextField descriptionCoursField;
    @FXML Label messageLabel;
    @FXML private TableView<Cours> tableCours;
    @FXML private TableColumn<Cours, String> colTitre;
    @FXML private TableColumn<Cours, String> colDescription;
    @FXML private TableColumn<Cours, String> colEnseignant;
    @FXML private TableColumn<Cours, Void> actionCol;


    private final ObservableList<Cours> coursList = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        enseignantComboBox.setItems(FXCollections.observableArrayList(DatabaseManager.getAllEnseignants() ));
        colTitre.setCellValueFactory(new PropertyValueFactory<>("titre"));
        colDescription.setCellValueFactory(new PropertyValueFactory<>("description"));
        colEnseignant.setCellValueFactory(cellData ->
        new SimpleStringProperty(
            cellData.getValue().getEnseignant().getPrenom() + " " +
            cellData.getValue().getEnseignant().getNom())
    );
        tableCours.setItems(coursList);

        chargerCours();
        ajouterColonneAction();
    }

    @FXML
    private void assignerCours() {
        Enseignant enseignant = enseignantComboBox.getValue();
        String titreCours = titreCoursField.getText();
        String descriptionCours = descriptionCoursField.getText();

        if (enseignant == null || titreCours.isEmpty() || descriptionCours.isEmpty()) {
            messageLabel.setText("Veuillez remplir tous les champs");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }
        String checkSql = "SELECT COUNT(*) FROM enseignant WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement checkStmt = conn.prepareStatement(checkSql)) {
            checkStmt.setInt(1, enseignant.getId());
            ResultSet rs = checkStmt.executeQuery();
            rs.next();
            if (rs.getInt(1) == 0) {
                messageLabel.setText("L'enseignant n'existe pas dans la base de données.");
                messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
                return;
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return;
        }

        String sql = "INSERT INTO cours (titre, description, enseignant_id) VALUES (?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setString(1, titreCours);
            stmt.setString(2, descriptionCours);
            stmt.setInt(3, enseignant.getId()); 
            stmt.executeUpdate();
            chargerCours();
            messageLabel.setText("Le cours a été assigné à " + enseignant.getPrenom() + " " + enseignant.getNom());
            messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void chargerCours() {
        coursList.clear();
        String sql = "SELECT c.id, c.titre, c.description, u.id as user_id, u.prenom, u.nom, u.email " +
                     "FROM cours c JOIN enseignant e ON c.enseignant_id = e.id " +
                     "JOIN utilisateur u ON e.id = u.id";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
                int id = rs.getInt("id");
                String titre = rs.getString("titre");
                String description = rs.getString("description");
                String prenom = rs.getString("prenom");
                String nom = rs.getString("nom");
                String email = rs.getString("email");
                int userId = rs.getInt("user_id");

                Enseignant enseignant =new Enseignant(prenom, nom, email, userId, "");
                Cours cours = new Cours(id, titre, description, enseignant);
                coursList.add(cours);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
    
    private void ajouterColonneAction() {
        actionCol.setCellFactory(col -> new TableCell<>() {
            private final Button deleteButton = new Button("Supprimer");

            {
                deleteButton.setStyle("-fx-background-color: red; -fx-text-fill: white; -fx-cursor: hand;");
                deleteButton.setOnAction(event -> {
                    Cours cours = getTableView().getItems().get(getIndex());
                    supprimerCours(cours);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(deleteButton);
                }
            }
        });
    }
    private void supprimerCours(Cours cours) {
        String sql = "DELETE FROM cours WHERE id = ?";
        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(sql)) {
            stmt.setInt(1, cours.getId());
            int affected = stmt.executeUpdate();
            if (affected > 0) {
                tableCours.getItems().remove(cours);
                messageLabel.setText("Cours supprimé avec succès !");
                messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
            }
        } catch (SQLException e) {
            e.printStackTrace();
            messageLabel.setText("Erreur lors de la suppression !");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
        }
    }
}
