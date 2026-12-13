package cl.duoc.umitashouse.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class CaballoController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}
