package co.edu.uniquindio.poo.pruebamapa;

import javafx.fxml.FXML;
import javafx.scene.web.WebView;
import javafx.scene.web.WebEngine;

public class Maincontroller {

    @FXML
    private WebView mapView;

    public void initialize() {
        WebEngine engine = mapView.getEngine();
        engine.load(getClass().getResource("/map.html").toExternalForm());
    }
}
