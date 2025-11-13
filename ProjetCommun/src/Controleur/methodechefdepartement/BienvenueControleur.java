package Controleur.methodechefdepartement;

import javafx.animation.KeyFrame;
import javafx.animation.Timeline;
import javafx.fxml.FXML;
import javafx.scene.Cursor;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.StackPane;
import javafx.util.Duration;

import java.awt.Desktop;
import java.net.URI;

public class BienvenueControleur {

    @FXML
    private StackPane stackPane;
    @FXML
    private AnchorPane bannerPane;

    @FXML
    private ImageView img1, img2, img3;

    private Timeline timeline;
    private int currentImageIndex = 0;

    @FXML
    public void initialize() {
        img1.setImage(new Image(getClass().getResource("/images/image2.jpeg").toExternalForm(), false));
        img2.setImage(new Image(getClass().getResource("/images/image3.jpg").toExternalForm(), false));
        img3.setImage(new Image(getClass().getResource("/images/image1.png").toExternalForm(), false));
        img1.setCursor(Cursor.HAND);
        img2.setCursor(Cursor.HAND);
        img3.setCursor(Cursor.HAND);
        setupImageView(img1);
        setupImageView(img2);
        setupImageView(img3);

        img1.setVisible(true);
        img2.setVisible(false);
        img3.setVisible(false);   
        startImageRotation();
        img1.setOnMouseClicked(e -> ouvrirLien("https://www.univ-thies.sn"));
        img2.setOnMouseClicked(e -> ouvrirLien("https://www.univ-thies.sn"));
        img3.setOnMouseClicked(e -> ouvrirLien("https://www.univ-thies.sn"));
    }

    private void setupImageView(ImageView img) {
        img.fitWidthProperty().bind(stackPane.widthProperty());
        img.fitHeightProperty().bind(stackPane.heightProperty());
        img.setPreserveRatio(false);  // Étire pour couvrir toute la zone
        img.setSmooth(false);         // Pour éviter le flou
    }

    private void startImageRotation() {
        timeline = new Timeline(new KeyFrame(Duration.seconds(2), e -> rotateImages()));
        timeline.setCycleCount(Timeline.INDEFINITE);
        timeline.play();
    }

    private void rotateImages() {
        img1.setVisible(false);
        img2.setVisible(false);
        img3.setVisible(false);

        switch (currentImageIndex) {
            case 0 -> img1.setVisible(true);
            case 1 -> img2.setVisible(true);
            case 2 -> img3.setVisible(true);
        }

        currentImageIndex = (currentImageIndex + 1) % 3;
    }

    private void ouvrirLien(String url) {
        try {
            Desktop.getDesktop().browse(new URI(url));
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}