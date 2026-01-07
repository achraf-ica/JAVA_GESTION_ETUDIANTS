import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.net.URL;

public class MainApp extends Application {
    @Override
    public void start(Stage primaryStage) throws Exception {
        // Le "/" au début est CRUCIAL : il cherche à la racine du dossier resources
        URL fxmlLocation = getClass().getResource("/MainView.fxml");

        if (fxmlLocation == null) {
            throw new RuntimeException("Fichier MainView.fxml non trouvé ! Vérifiez le dossier src/main/resources.");
        }

        FXMLLoader loader = new FXMLLoader(fxmlLocation);
        primaryStage.setTitle("Système de Gestion Scolaire");
        primaryStage.setScene(new Scene(loader.load()));
        primaryStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}