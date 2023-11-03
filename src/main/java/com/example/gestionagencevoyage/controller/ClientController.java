package com.example.gestionagencevoyage.controller;

import com.example.gestionagencevoyage.GestionAgenceVoyageApp;
import com.example.gestionagencevoyage.entity.ClientEntity;
import com.example.gestionagencevoyage.repository.ClientRepository;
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

    private ClientEntity clientToEdit;
    private Stage addClientStage;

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
    private Button clientFormButton;
    @FXML
    private Label formLabel;
    @FXML
    private Text detailNom;
    @FXML
    private Text detailPrenom;
    @FXML
    private Text detailAdresse;
    @FXML
    private Text detailTelephone;
    @FXML
    private Text detailEmail;
    @FXML
    private Button detailBtnFermer;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        configureActionColumn();
        loadAllClients();
    }

    @FXML
    public void openAddClientForm() {
        clientToEdit = null;
        showClientForm("Ajouter", null);
    }

    public void openEditClientForm(ClientEntity client) {
        clientToEdit = client;
        showClientForm("Modifier", client);
    }

    private void showClientForm(String title, ClientEntity client) {
        try {
            FXMLLoader fxmlLoader = new FXMLLoader(Objects.requireNonNull(getClass().getResource("/gestion_client/formulaire_client.fxml")));
            fxmlLoader.setControllerFactory(GestionAgenceVoyageApp.getConfigurableApplicationContext()::getBean);
            Parent root = fxmlLoader.load();

            addClientStage = new Stage();
            addClientStage.initModality(Modality.WINDOW_MODAL);
            addClientStage.initOwner(clientList.getScene().getWindow());

            addClientStage.setTitle(title + " un Client");
            formLabel.setText(title + " un Client");
            clientFormButton.setText(title);

            if (client != null) {
                fillClientFormFields(client);
            }

            clientFormButton.setOnAction(event -> {
                if (clientToEdit != null) {
                    updateClient();
                } else {
                    addClient();
                }
            });

            addClientStage.setScene(new Scene(root));
            addClientStage.showAndWait();
            loadAllClients();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void fillClientFormFields(ClientEntity client) {
        clientNameTextField.setText(client.getNom());
        clientSurnameTextField.setText(client.getPrenom());
        clientAddressTextField.setText(client.getAdresse());
        clientPhoneNumberTextField.setText(client.getNumeroTelephone());
        clientEmailTextField.setText(client.getEmail());
    }

    public void addClient() {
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

    public void updateClient() {
        if (clientToEdit != null) {
            String nomValue = clientNameTextField.getText();
            String prenomValue = clientSurnameTextField.getText();
            String adresseValue = clientAddressTextField.getText();
            String telephoneValue = clientPhoneNumberTextField.getText();
            String emailValue = clientEmailTextField.getText();

            clientToEdit.setNom(nomValue);
            clientToEdit.setPrenom(prenomValue);
            clientToEdit.setAdresse(adresseValue);
            clientToEdit.setNumeroTelephone(telephoneValue);
            clientToEdit.setEmail(emailValue);

            clientRepository.save(clientToEdit);
            clientToEdit = null;

            clearFormFields();
            addClientStage.close();
        }
    }

    private void clearFormFields() {
        clientNameTextField.clear();
        clientSurnameTextField.clear();
        clientAddressTextField.clear();
        clientPhoneNumberTextField.clear();
        clientEmailTextField.clear();
    }

    private void configureActionColumn() {
        TableColumn<ClientEntity, Integer> actionColumn = new TableColumn<>("Action");
        actionColumn.setSortable(false);

        actionColumn.setCellFactory(param -> new TableCell<ClientEntity, Integer>() {
            final Button detailButton = new Button("Détail");
            final Button editButton = new Button("Modifier");
            final Button deleteButton = new Button("Supprimer");

            {
                detailButton.setOnAction(event -> viewClientDetails(getTableView().getItems().get(getIndex())));
                editButton.setOnAction(event -> openEditClientForm(getTableView().getItems().get(getIndex())));
                deleteButton.setOnAction(event -> deleteClient(getTableView().getItems().get(getIndex())));
            }

            @Override
            protected void updateItem(Integer item, boolean empty) {
                super.updateItem(item, empty);
                if (empty) {
                    setGraphic(null);
                } else {
                    HBox buttonBox = new HBox(detailButton, editButton, deleteButton);
                    buttonBox.setSpacing(5);
                    setGraphic(buttonBox);
                }
            }
        });

        clientList.getColumns().add(actionColumn);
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

    private void deleteClient(ClientEntity client) {
        clientRepository.delete(client);
        loadAllClients();
    }

    private void loadAllClients() {
        List<ClientEntity> clients = clientRepository.findAll();
        clientList.getItems().setAll(clients);
    }
}
