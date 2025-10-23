package co.edu.uniquindio.poo.pruebamapa;

import javafx.application.Application;
import javafx.scene.Scene;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import java.io.File;

public class HelloApplication extends Application {

    @Override
    public void start(Stage stage) {
        WebView webView = new WebView();

        try {
            // Ruta al archivo map.html dentro de tu proyecto
            File htmlFile = new File("src/main/resources/map.html");
            webView.getEngine().load(htmlFile.toURI().toString());

            Scene scene = new Scene(webView, 1000, 700);
            stage.setTitle("Mapa con OSRM Local");
            stage.setScene(scene);
            stage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    public static void main(String[] args) {
        launch(args);
    }
}
