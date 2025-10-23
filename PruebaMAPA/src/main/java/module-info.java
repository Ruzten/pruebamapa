module co.edu.uniquindio.poo.pruebamapa {
    requires javafx.controls;
    requires javafx.fxml;
    requires javafx.web;
    requires jdk.jsobject;
    requires java.net.http;
    requires com.google.gson;


    opens co.edu.uniquindio.poo.pruebamapa to javafx.fxml;
    exports co.edu.uniquindio.poo.pruebamapa;
}