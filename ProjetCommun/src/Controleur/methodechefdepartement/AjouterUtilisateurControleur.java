package Controleur.methodechefdepartement;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import ProjetCommun.DatabaseManager;
import ProjetCommun.Utilisateur;
import javafx.beans.property.SimpleStringProperty;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;

public class AjouterUtilisateurControleur {

    @FXML private ComboBox<String> typeUtilisateur;
    @FXML private TextField prenomField, nomField, emailField;
    @FXML private PasswordField motDePasseField;
    @FXML private Label messageLabel;
    @FXML private TableView<Utilisateur> tableUtilisateurs;
    @FXML private TableColumn<Utilisateur, String> colPrenom;
    @FXML private TableColumn<Utilisateur, String> colNom;
    @FXML private TableColumn<Utilisateur, String> colEmail;
    @FXML private TableColumn<Utilisateur, String> colRole;
    @FXML private TableColumn<Utilisateur, Void> colAction;

    private final ObservableList<Utilisateur> listeUtilisateurs = FXCollections.observableArrayList();

    @FXML
    public void initialize() {
        typeUtilisateur.setItems(FXCollections.observableArrayList("enseignant", "responsable"));
        initialiserColonnesTable();
        chargerUtilisateurs();
    }

    @FXML
    private void AjouterUtilisateur() {
        String type = typeUtilisateur.getValue();
        String prenom = prenomField.getText();
        String nom = nomField.getText();
        String email = emailField.getText();
        String motDePasse = motDePasseField.getText();

        if (type == null || prenom.isEmpty() || nom.isEmpty() || email.isEmpty() || motDePasse.isEmpty()) {
            messageLabel.setText("Tous les champs doivent être remplis.");
            messageLabel.setStyle("-fx-text-fill: red; -fx-font-weight: bold;");
            return;
        }

        String insertUtilisateur = "INSERT INTO utilisateur (prenom, nom, email, motDePasse, role) VALUES (?, ?, ?, ?, ?)";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(insertUtilisateur, PreparedStatement.RETURN_GENERATED_KEYS)) {

            stmt.setString(1, prenom);
            stmt.setString(2, nom);
            stmt.setString(3, email);
            stmt.setString(4, motDePasse);
            stmt.setString(5, type);
            stmt.executeUpdate();

            ResultSet generatedKeys = stmt.getGeneratedKeys();
            if (generatedKeys.next()) {
                int utilisateurId = generatedKeys.getInt(1);

                if ("enseignant".equals(type)) {
                    String insertEnseignant = "INSERT INTO enseignant (id) VALUES (?)";
                    try (PreparedStatement stmtEns = conn.prepareStatement(insertEnseignant)) {
                        stmtEns.setInt(1, utilisateurId);
                        stmtEns.executeUpdate();
                    }
                } else if ("responsable".equals(type)) {
                    String insertResponsable = "INSERT INTO responsable (id) VALUES (?)";
                    try (PreparedStatement stmtResp = conn.prepareStatement(insertResponsable)) {
                        stmtResp.setInt(1, utilisateurId);
                        stmtResp.executeUpdate();
                    }
                }

                messageLabel.setText("Utilisateur ajouté avec succès !");
                messageLabel.setStyle("-fx-text-fill: green; -fx-font-weight: bold;");
                clearFields();
                chargerUtilisateurs();
            }

        } catch (SQLException e) {
            e.printStackTrace();
            messageLabel.setText("Erreur lors de l'ajout.");
            messageLabel.setStyle("-fx-text-fill: red;");
        }
    }

    private void clearFields() {
        prenomField.clear();
        nomField.clear();
        emailField.clear();
        motDePasseField.clear();
        typeUtilisateur.setValue(null);
    }

    private void initialiserColonnesTable() {
        colPrenom.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getPrenom()));
        colNom.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getNom()));
        colEmail.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getEmail()));
        colRole.setCellValueFactory(cellData -> new SimpleStringProperty(cellData.getValue().getRole()));

        colAction.setCellFactory(col -> new TableCell<>() {
            private final Button deleteBtn = new Button("Supprimer");

            {
                deleteBtn.setStyle("-fx-background-color: #e53935; -fx-text-fill: white; -fx-cursor: hand;");
                deleteBtn.setOnAction(e -> {
                    Utilisateur utilisateur = getTableView().getItems().get(getIndex());
                    supprimerUtilisateur(utilisateur);
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    setGraphic(deleteBtn);
                }
            }
        });

        tableUtilisateurs.setItems(listeUtilisateurs);
    }

    private void chargerUtilisateurs() {
        listeUtilisateurs.clear();
        String query = "SELECT id, prenom, nom, email, role FROM utilisateur WHERE role IN ('enseignant', 'responsable')";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(query);
             ResultSet rs = stmt.executeQuery()) {

            while (rs.next()) {
            	Utilisateur u = new Utilisateur();
            	u.setId(rs.getInt("id"));
            	u.setPrenom(rs.getString("prenom"));
            	u.setNom(rs.getString("nom"));
            	u.setEmail(rs.getString("email"));
            	u.setRole(rs.getString("role"));
                listeUtilisateurs.add(u);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    private void supprimerUtilisateur(Utilisateur utilisateur) {
        String deleteQuery = "DELETE FROM utilisateur WHERE id = ?";

        try (Connection conn = DatabaseManager.getConnection();
             PreparedStatement stmt = conn.prepareStatement(deleteQuery)) {

            stmt.setInt(1, utilisateur.getId());
            stmt.executeUpdate();
            listeUtilisateurs.remove(utilisateur);
            chargerUtilisateurs();

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}