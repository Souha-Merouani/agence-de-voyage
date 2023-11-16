package com.example.gestionagencevoyage.controller;

import com.example.gestionagencevoyage.entity.ClientEntity;
import com.example.gestionagencevoyage.repository.ClientRepository;
import com.example.gestionagencevoyage.repository.VoyageRepository;
import com.example.gestionagencevoyage.utils.ActionColumnUtil;
import com.example.gestionagencevoyage.utils.GestionVoyageUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TitledPane;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

@Component
public class VoyageController implements Initializable {

    @Autowired
    private VoyageRepository voyageRepository;
    @Autowired
    private ClientRepository clientRepository;

    @FXML
    private TableView<ClientEntity> clientList;

    private Stage voyageFormStage;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (clientList != null) {
            configureSelectColumn();
            loadAllClients();
        }
    }

    public void ajouterVoyage(ActionEvent actionEvent) throws IOException {
        Parent root = GestionVoyageUtils.loadFxml("/gestion_voyage/formulaire_voyage.fxml");

        // Create a new stage for the destination form.
        voyageFormStage = new Stage();
        voyageFormStage.initModality(Modality.WINDOW_MODAL);

        voyageFormStage.setScene(new Scene(root));
        voyageFormStage.showAndWait();
    }

    private void configureSelectColumn() {
        // Create and configure a select column with a callback for the select action.
        TableColumn<ClientEntity, Void> selectColumn = ActionColumnUtil.createSelectOnly("Action", new ActionColumnUtil.SelectCallback<ClientEntity>() {
            @Override
            public void onSelect(ClientEntity item) {
                handleSelectClient(item);
            }
        });

        clientList.getColumns().add(selectColumn);
    }

    /**
     * Loads all clients from the repository and populates the client list.
     */
    private void loadAllClients() {
        // Retrieve all clients from the repository and populate the client list.
        List<ClientEntity> clients = clientRepository.findAll();
        clientList.getItems().setAll(clients);
    }

    private void handleSelectClient(ClientEntity item) {
        System.out.println(item);
    }


}
