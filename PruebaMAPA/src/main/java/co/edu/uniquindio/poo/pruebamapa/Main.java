package co.edu.uniquindio.poo.pruebamapa;

import javafx.application.Application;
import javafx.concurrent.Worker;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.web.WebEngine;
import javafx.scene.web.WebView;
import javafx.stage.Stage;
import netscape.javascript.JSObject;

import java.net.http.*;
import java.net.URI;
import com.google.gson.*;

public class Main extends Application {

    private double[] origen = new double[2];
    private double[] destino = new double[2];
    private int clicks = 0;
    private Label infoLabel;

    @Override
    public void start(Stage stage) {
        WebView webView = new WebView();
        WebEngine engine = webView.getEngine();

        infoLabel = new Label("Haz clic en el mapa: primero el origen, luego el destino.");

        BorderPane root = new BorderPane();
        root.setCenter(webView);
        root.setBottom(infoLabel);

        Scene scene = new Scene(root, 900, 600);
        stage.setTitle("Mapa con OSRM");
        stage.setScene(scene);
        stage.show();

        engine.load(getClass().getResource("/map.html").toExternalForm());

        // Cuando el mapa esté listo
        engine.getLoadWorker().stateProperty().addListener((obs, oldState, newState) -> {
            if (newState == Worker.State.SUCCEEDED) {
                JSObject window = (JSObject) engine.executeScript("window");
                window.setMember("javaConnector", new JavaConnector());
            }
        });
    }

    public class JavaConnector {
        public void receiveCoordinates(double lat, double lng, int index) {
            if (index == 1) {
                origen[0] = lat;
                origen[1] = lng;
                infoLabel.setText("Origen seleccionado ✓ — ahora elige el destino.");
            } else if (index == 2) {
                destino[0] = lat;
                destino[1] = lng;
                infoLabel.setText("Destino seleccionado ✓ — calculando ruta...");
                calcularRuta();
            }
        }
    }

    private void calcularRuta() {
        try {
            String url = "http://localhost:5000/route/v1/driving/"
                    + origen[1] + "," + origen[0] + ";"
                    + destino[1] + "," + destino[0]
                    + "?overview=false";

            HttpClient client = HttpClient.newHttpClient();
            HttpRequest request = HttpRequest.newBuilder()
                    .uri(URI.create(url))
                    .build();

            HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());

            JsonObject root = JsonParser.parseString(response.body()).getAsJsonObject();
            JsonObject route = root.getAsJsonArray("routes").get(0).getAsJsonObject();

            double distancia = route.get("distance").getAsDouble() / 1000; // km
            double duracion = route.get("duration").getAsDouble() / 60;   // min

            infoLabel.setText(String.format("Distancia: %.2f km | Duración: %.1f min", distancia, duracion));

        } catch (Exception e) {
            infoLabel.setText("Error al calcular ruta: " + e.getMessage());
        }
    }

    public static void main(String[] args) {
        launch();
    }
}
