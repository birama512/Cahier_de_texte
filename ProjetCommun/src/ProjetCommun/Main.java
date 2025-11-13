package ProjetCommun;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.image.Image;
import javafx.stage.Stage;
import javafx.scene.layout.AnchorPane;

public class Main extends Application {
	public void start(Stage primaryStage) throws Exception{
		try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/fxml/login.fxml"));
            AnchorPane root = loader.load();
            Image icon = new Image("file:src/ressource/images/logo_ut.png");
            primaryStage.getIcons().add(icon);
            primaryStage.setTitle("Cahier de texte");
            primaryStage.setScene(new Scene(root, 400, 300));
            primaryStage.setMaximized(true);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
	}
	public static void main(String[] args) {
		launch(args);
	}

}
