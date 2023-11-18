package com.example.gestionagencevoyage.controller;

import com.example.gestionagencevoyage.entity.ClientEntity;
import com.example.gestionagencevoyage.entity.DestinationEntity;
import com.example.gestionagencevoyage.entity.VoyageEntity;
import com.example.gestionagencevoyage.repository.ClientRepository;
import com.example.gestionagencevoyage.repository.DestinationRepository;
import com.example.gestionagencevoyage.repository.VoyageRepository;
import com.example.gestionagencevoyage.utils.ActionColumnUtil;
import com.example.gestionagencevoyage.utils.GestionVoyageUtils;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.TextField;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.IOException;
import java.net.URL;
import java.time.LocalDate;
import java.util.List;
import java.util.ResourceBundle;

@Component
public class VoyageController implements Initializable {

    public DatePicker dateDepart;
    public DatePicker dateRetour;
    public TextField nbrPersonne;
    public TextField totalAPayer;
    @Autowired
    private VoyageRepository voyageRepository;
    @Autowired
    private ClientRepository clientRepository;
    @Autowired
    private DestinationRepository destinationRepository;
    private ClientEntity selectedClient = null;
    private DestinationEntity selectedDestination = null;

    @FXML
    private TableView<ClientEntity> clientList;

    @FXML
    public TableView<DestinationEntity> destinationList;

    private Stage voyageFormStage;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (clientList != null) {
            configureSelectColumnClientList();
            loadAllClients();
        }
        if (destinationList != null) {
            configureSelectColumnDestinationList();
            loadAllDestinations();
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

    public void addTrip(ActionEvent actionEvent) {
        // Check if both client and destination are selected
        if (selectedClient == null || selectedDestination == null) {
            // Display an error message or handle the case where either client or destination is not selected
            return;
        }

        // Retrieve the selected dates, number of persons, and total amount to pay from the UI elements
        LocalDate departureDate = dateDepart.getValue();
        LocalDate returnDate = dateRetour.getValue();
        int numberOfPersons = Integer.parseInt(nbrPersonne.getText());

        // Update placesDisponibles in the selected destination
        selectedDestination.setPlacesDisponibles(selectedDestination.getPlacesDisponibles() - numberOfPersons);
        destinationRepository.save(selectedDestination);

        // Create a new VoyageEntity and set its properties
        VoyageEntity newVoyage = new VoyageEntity();
        newVoyage.setClient(selectedClient);
        newVoyage.setDestination(selectedDestination);
        newVoyage.setDateDepart(departureDate);
        newVoyage.setDateRetour(returnDate);
        newVoyage.setNombrePersonnes(numberOfPersons);
        newVoyage.setTotalAPayer(numberOfPersons * selectedDestination.getPrixParPersonne());

        // Save the new voyage to the database using the repository
        voyageRepository.save(newVoyage);

        selectedClient = null;
        selectedDestination = null;

        // Close the voyage form stage
        if (voyageFormStage != null) {
            voyageFormStage.close();
        }
    }

    private void configureSelectColumnClientList() {
        // Create and configure a select column with a callback for the select action.
        TableColumn<ClientEntity, Void> selectColumn = ActionColumnUtil.createSelectOnly("Action", new ActionColumnUtil.SelectCallback<ClientEntity>() {
            @Override
            public void onSelect(ClientEntity item) {
                handleSelectClient(item);
            }
        });

        clientList.getColumns().add(selectColumn);
    }

    private void configureSelectColumnDestinationList() {
        // Create and configure a select column with a callback for the select action.
        TableColumn<DestinationEntity, Void> selectColumn = ActionColumnUtil.createSelectOnly("Action", new ActionColumnUtil.SelectCallback<DestinationEntity>() {
            @Override
            public void onSelect(DestinationEntity item) {
                handleSelectDestination(item);
            }
        });

        destinationList.getColumns().add(selectColumn);
    }

    /**
     * Loads all clients from the repository and populates the client list.
     */
    private void loadAllClients() {
        // Retrieve all clients from the repository and populate the client list.
        List<ClientEntity> clients = clientRepository.findAll();
        clientList.getItems().setAll(clients);
    }

    /**
     * Loads all destinations from the database and updates the destination list view.
     */
    private void loadAllDestinations() {
        List<DestinationEntity> destinations = destinationRepository.findAll();
        destinationList.getItems().setAll(destinations);
    }

    private void handleSelectClient(ClientEntity item) {
        selectedClient = item;
    }

    private void handleSelectDestination(DestinationEntity item) {
        selectedDestination = item;
    }


}
