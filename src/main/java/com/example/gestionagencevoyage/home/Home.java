package com.example.gestionagencevoyage.home;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

import java.io.IOException;
import java.util.Objects;

public class Home {

    public static void loadView(Stage stage) throws IOException {
        Parent view = FXMLLoader.load(Objects.requireNonNull(Home.class.getResource("/home/home.fxml")));
        stage.setScene(new Scene(view));
        stage.show();
    }
}
