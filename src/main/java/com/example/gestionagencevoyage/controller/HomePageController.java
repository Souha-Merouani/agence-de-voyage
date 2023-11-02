package com.example.gestionagencevoyage.controller;

import com.example.gestionagencevoyage.GestionAgenceVoyageApp;
import com.example.gestionagencevoyage.entity.ClientEntity;
import com.example.gestionagencevoyage.repository.ClientRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

@Component
public class HomePageController implements Initializable {

    @Autowired
    private ClientRepository clientRepository;

    @FXML
    private TableView<ClientEntity> clientList;

    private void loadUsers() {
        List<ClientEntity> users = clientRepository.findAll();
        clientList.getItems().setAll(users);
    }


    @FXML
    void addClient(ActionEvent event) {

    }

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        loadUsers();
    }

    public static void loadView(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Objects.requireNonNull(HomePageController.class.getResource("/home_page.fxml")));
        fxmlLoader.setControllerFactory(GestionAgenceVoyageApp.getConfigurableApplicationContext()::getBean);
        Parent view = fxmlLoader.load();
        stage.setScene(new Scene(view));
        stage.show();
    }

}
