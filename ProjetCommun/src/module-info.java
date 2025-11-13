module ProjetCommun {
	requires javafx.controls;
	requires transitive javafx.graphics;
    requires javafx.fxml;
    opens ProjetCommun to javafxml;
    opens Controleur to javafx.fxml;
    requires transitive java.sql;
	requires java.prefs;
	requires java.desktop;
	requires javafx.base;
	exports ProjetCommun;
	opens Controleur.methodechefdepartement to javafx.fxml;
	exports Controleur.methodechefdepartement;
	opens Controleur.methodeenseignant to javafx.fxml;
	exports Controleur.methodeenseignant;
	exports Controleur.methoderesponsable;
	opens Controleur.methoderesponsable to javafx.fxml;
	requires com.github.librepdf.openpdf;
	requires jakarta.mail;
	requires jakarta.activation;
}