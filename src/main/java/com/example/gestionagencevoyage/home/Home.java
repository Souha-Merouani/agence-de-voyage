package com.example.gestionagencevoyage.home;

import com.example.gestionagencevoyage.GestionAgenceVoyageApp;
import com.example.gestionagencevoyage.entity.UserEntity;
import com.example.gestionagencevoyage.repository.UserRepository;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableView;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@Component
public class Home {

    @Autowired
    private UserRepository userRepository;

    @FXML
    private TableView<UserEntity> userTable;

    @FXML
    public void loadUsers() {
        List<UserEntity> users = userRepository.findAll();
        userTable.getItems().setAll(users);
    }

    public static void loadView(Stage stage) throws IOException {
        FXMLLoader fxmlLoader = new FXMLLoader(Objects.requireNonNull(Home.class.getResource("/home/home.fxml")));
        fxmlLoader.setControllerFactory(GestionAgenceVoyageApp.getConfigurableApplicationContext()::getBean);
        Parent view = fxmlLoader.load();
        stage.setScene(new Scene(view));
        stage.show();
    }
}
