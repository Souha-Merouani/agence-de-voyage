package com.example.gestionagencevoyage;

import javafx.fxml.FXML;
import javafx.scene.control.Label;

public class GestionAgenceVoyageController {
    @FXML
    private Label welcomeText;

    @FXML
    protected void onHelloButtonClick() {
        welcomeText.setText("Welcome to JavaFX Application!");
    }
}