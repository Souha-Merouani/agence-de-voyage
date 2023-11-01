package com.example.gestionagencevoyage;

import com.example.gestionagencevoyage.home.Home;
import javafx.application.Application;
import javafx.stage.Stage;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.context.annotation.Configuration;

import java.io.IOException;

@Configuration
@SpringBootApplication
public class GestionAgenceVoyageApp extends Application {
    private ConfigurableApplicationContext configurableApplicationContext;

    public static void main(String[] args) {
        launch(args);
    }

    @Override
    public void start(Stage stage) throws IOException {
        Home.loadView(stage);
    }

    @Override
    public void init() throws Exception {
        this.configurableApplicationContext = SpringApplication.run(GestionAgenceVoyageApp.class);
    }

    @Override
    public void stop() throws Exception {
        this.configurableApplicationContext.close();
    }
}