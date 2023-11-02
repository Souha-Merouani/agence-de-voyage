package com.example.gestionagencevoyage.controller;

import com.example.gestionagencevoyage.entity.ClientEntity;
import com.example.gestionagencevoyage.repository.ClientRepository;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.control.TableView;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

@Component
public class ClientController implements Initializable {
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
}
