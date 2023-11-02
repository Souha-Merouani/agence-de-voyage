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
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.Objects;
import java.util.ResourceBundle;

@Component
public class ClientController implements Initializable {

    @Autowired
    private ClientRepository clientRepository;

    @FXML
    private TableView<ClientEntity> clientList;

    @FXML
    private TextField formulaireAjoutNom;
    @FXML
    private TextField formulaireAjoutPrenom;
    @FXML
    private TextField formulaireAjoutAdresse;
    @FXML
    private TextField formulaireAjoutTelephone;
    @FXML
    private TextField formulaireAjoutEmail;

    private Stage addClientStage;

    /**
     * Initializes the controller.
     *
     * @param location   The location used to resolve relative paths for the root object.
     * @param resources  The resources used to localize the root object.
     */
    @Override
    public void initialize(URL location, ResourceBundle resources) {
        fetchAllClient();
    }

    /**
     * Event handler for adding a new client.
     *
     * @param event  The ActionEvent triggered when the "Ajouter Client" button is clicked.
     */
    @FXML
    void addClient(ActionEvent event) {
        openAddClientForm();
    }

    /**
     * Opens the "Add Client" form as a modal dialog.
     */
    private void openAddClientForm() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/gestion_client/formulaire_ajout_client.fxml")));
            fxmlLoader.setControllerFactory(GestionAgenceVoyageApp.getConfigurableApplicationContext()::getBean);
            Parent root = fxmlLoader.load();

            addClientStage = new Stage();
            addClientStage.initModality(Modality.WINDOW_MODAL);
            addClientStage.initOwner(clientList.getScene().getWindow());

            Scene scene = new Scene(root);
            addClientStage.setTitle("Ajout d'un nouveau Client");
            addClientStage.setScene(scene);

            addClientStage.showAndWait();
            // After the form is closed, refresh the client list
            fetchAllClient();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Event handler for saving a new client from the "Add Client" form.
     *
     * @param actionEvent  The ActionEvent triggered when the "Save" button is clicked on the form.
     */
    @FXML
    public void formAddClient(ActionEvent actionEvent) {
        String nomValue = formulaireAjoutNom.getText();
        String prenomValue = formulaireAjoutPrenom.getText();
        String adresseValue = formulaireAjoutAdresse.getText();
        String telephoneValue = formulaireAjoutTelephone.getText();
        String emailValue = formulaireAjoutEmail.getText();

        ClientEntity newClient = new ClientEntity(nomValue, prenomValue, adresseValue, telephoneValue, emailValue);
        clientRepository.save(newClient);

        formulaireAjoutNom.clear();
        formulaireAjoutPrenom.clear();
        formulaireAjoutAdresse.clear();
        formulaireAjoutTelephone.clear();
        formulaireAjoutEmail.clear();

        // Close the Add Client form after saving
        addClientStage.close();
    }

    /**
     * Fetches all clients from the database and populates the clientList TableView.
     */
    private void fetchAllClient() {
        List<ClientEntity> users = clientRepository.findAll();
        clientList.getItems().setAll(users);
    }
}
