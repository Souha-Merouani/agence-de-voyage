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
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.scene.text.Text;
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

    private boolean isGenerateActionButton = false;
    private ClientEntity clientToUpdate; // Store the client being updated

    @FXML
    private TableView<ClientEntity> clientList;

    @FXML
    private TextField clientNameTextField;
    @FXML
    private TextField clientSurnameTextField;
    @FXML
    private TextField clientAddressTextField;
    @FXML
    private TextField clientPhoneNumberTextField;
    @FXML
    private TextField clientEmailTextField;
    @FXML
    public Button clientFormButton;
    @FXML
    public Label formLabel;
    @FXML
    public Text detailNom;
    @FXML
    public Text detailPrenom;
    @FXML
    public Text detailAdresse;
    @FXML
    public Text detailTelephone;
    @FXML
    public Text detailEmail;
    @FXML
    public Button detailBtnFermer;

    private Stage addClientStage;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (!isGenerateActionButton) {
            configureActionColumn();
            isGenerateActionButton = true;
        }
        fetchAllClient();
    }

    @FXML
    void addClient(ActionEvent event) {
        clientToUpdate = null; // Reset the clientToUpdate for adding a new client
        openAddClientForm();
    }

    private void openAddClientForm() {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/gestion_client/formulaire_client.fxml")));
            fxmlLoader.setControllerFactory(GestionAgenceVoyageApp.getConfigurableApplicationContext()::getBean);
            Parent root = fxmlLoader.load();

            addClientStage = new Stage();
            addClientStage.initModality(Modality.WINDOW_MODAL);
            addClientStage.initOwner(clientList.getScene().getWindow());

            String currentButtonName = clientToUpdate != null ? "Modifier" : "Ajouter";
            addClientStage.setTitle(currentButtonName + " un Client");
            formLabel.setText(currentButtonName + " un Client");

            if (clientToUpdate != null) {
                clientNameTextField.setText(clientToUpdate.getNom());
                clientSurnameTextField.setText(clientToUpdate.getPrenom());
                clientAddressTextField.setText(clientToUpdate.getAdresse());
                clientPhoneNumberTextField.setText(clientToUpdate.getNumeroTelephone());
                clientEmailTextField.setText(clientToUpdate.getEmail());
            }
            clientFormButton.setOnAction(clientToUpdate != null ? this::formUpdateClient : this::formAddClient);
            clientFormButton.setText(currentButtonName);
            addClientStage.setScene(new Scene(root));
            addClientStage.showAndWait();
            fetchAllClient();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    @FXML
    public void formAddClient(ActionEvent actionEvent) {
        String nomValue = clientNameTextField.getText();
        String prenomValue = clientSurnameTextField.getText();
        String adresseValue = clientAddressTextField.getText();
        String telephoneValue = clientPhoneNumberTextField.getText();
        String emailValue = clientEmailTextField.getText();

        ClientEntity newClient = new ClientEntity(nomValue, prenomValue, adresseValue, telephoneValue, emailValue);
        clientRepository.save(newClient);

        clearFormFields();
        addClientStage.close();
    }

    @FXML
    public void formUpdateClient(ActionEvent actionEvent) {
        if (clientToUpdate != null) {
            String nomValue = clientNameTextField.getText();
            String prenomValue = clientSurnameTextField.getText();
            String adresseValue = clientAddressTextField.getText();
            String telephoneValue = clientPhoneNumberTextField.getText();
            String emailValue = clientEmailTextField.getText();

            clientToUpdate.setNom(nomValue);
            clientToUpdate.setPrenom(prenomValue);
            clientToUpdate.setAdresse(adresseValue);
            clientToUpdate.setNumeroTelephone(telephoneValue);
            clientToUpdate.setEmail(emailValue);

            clientRepository.save(clientToUpdate);
            clientToUpdate = null; // Reset the clientToUpdate

            clearFormFields();
            addClientStage.close();
        }
    }

    private void viewClientDetails(ClientEntity client) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/gestion_client/detail_client.fxml")));
            fxmlLoader.setControllerFactory(GestionAgenceVoyageApp.getConfigurableApplicationContext()::getBean);
            Parent root = fxmlLoader.load();

            Stage detailsStage = new Stage();
            detailsStage.initModality(Modality.WINDOW_MODAL);
            detailsStage.initOwner(clientList.getScene().getWindow());
            detailsStage.setTitle("Détails du Client");

            // Inject the client information into the details view
            detailNom.setText(client.getNom());
            detailPrenom.setText(client.getPrenom());
            detailAdresse.setText(client.getAdresse());
            detailTelephone.setText(client.getNumeroTelephone());
            detailEmail.setText(client.getEmail());

            detailBtnFermer.setOnAction(event -> detailsStage.close());
            detailsStage.setScene(new Scene(root));
            detailsStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }


    private void configureActionColumn() {
        TableColumn<ClientEntity, Integer> actionColumn = new TableColumn<>("Action");
        actionColumn.setSortable(false);

        actionColumn.setCellFactory(param -> new TableCell<ClientEntity, Integer>() {
            final Button detailButton = new Button("Détail");
            final Button updateButton = new Button("Modifier");
            final Button deleteButton = new Button("Supprimer");

            {
                detailButton.setOnAction(event -> viewClientDetails(getTableView().getItems().get(getIndex())));
                updateButton.setOnAction(event -> updateClient(getTableView().getItems().get(getIndex())));
                deleteButton.setOnAction(event -> deleteClient(getTableView().getItems().get(getIndex())));
            }

            @Override
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox buttonBox = new HBox(detailButton, updateButton, deleteButton);
                    buttonBox.setSpacing(5);
                    setGraphic(buttonBox);
                }
            }
        });

        clientList.getColumns().add(actionColumn);
    }

    private void deleteClient(ClientEntity client) {
        clientRepository.delete(client);
        fetchAllClient();
    }

    private void clearFormFields() {
        clientNameTextField.clear();
        clientSurnameTextField.clear();
        clientAddressTextField.clear();
        clientPhoneNumberTextField.clear();
        clientEmailTextField.clear();
    }

    private void updateClient(ClientEntity client) {
        clientToUpdate = client;
        openAddClientForm();
    }

    private void fetchAllClient() {
        List<ClientEntity> clients = clientRepository.findAll();
        clientList.getItems().setAll(clients);
    }
}
