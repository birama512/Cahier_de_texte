//package Controleur.methodechefdepartement;
//
//import javafx.fxml.FXML;
//import javafx.scene.control.Label;
//import javafx.scene.layout.VBox;
//
//import java.util.List;
//
//import ProjetCommun.Cours;
//import ProjetCommun.DatabaseManager;
//import ProjetCommun.Enseignant;
//import ProjetCommun.Seance;
//
//public class VoirFicheControleur {
//
//    @FXML private VBox contenuFiche;
//
//    @FXML
//    public void initialize() {
//    	List<Enseignant> enseignants = DatabaseManager.getAllEnseignants();
//        for (Enseignant enseignant : enseignants) {
//            Label nomEnseignant = new Label("👨‍🏫 " + enseignant.getPrenom() +" " +enseignant.getNom());
//            nomEnseignant.setStyle("-fx-font-size: 22px; -fx-font-weight: bold;");
//            VBox blocEnseignant = new VBox(nomEnseignant);
//            blocEnseignant.setSpacing(10);
//            blocEnseignant.setStyle("-fx-padding: 10; -fx-background-color: #f0f0f0; -fx-border-radius: 5;-fx-font-size:17px");
//
//            List<Cours> coursList = DatabaseManager.getCoursParEnseignant(enseignant.getId());
//
//            for (Cours cours : coursList) {
//                Label coursLabel = new Label("📚 Cours : " + cours.getTitre());
//                VBox blocCours = new VBox(coursLabel);
//
//                List<Seance> seances = DatabaseManager.getSeancesParCours(cours.getId());
//                for (Seance s : seances) {
//                    Label seanceLabel = new Label("• " + s.getTitre() + " | " + s.getDate() + " " + s.getHeure()
//                            + " | " + (s.isValide() ? "Validée ✅" : "Non validée ❌"));
//                    seanceLabel.setWrapText(true);
//                    blocCours.getChildren().add(seanceLabel);
//                }
//
//                blocCours.setStyle("-fx-padding: 5 0 5 20;");
//                blocEnseignant.getChildren().add(blocCours);
//            }
//
//            contenuFiche.getChildren().add(blocEnseignant);
//        }
//    }
//}
