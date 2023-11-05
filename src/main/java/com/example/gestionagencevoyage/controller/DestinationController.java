package com.example.gestionagencevoyage.controller;

import com.example.gestionagencevoyage.entity.DestinationEntity;
import com.example.gestionagencevoyage.repository.DestinationRepository;
import com.example.gestionagencevoyage.utils.ActionColumnUtil;
import com.example.gestionagencevoyage.utils.GestionVoyageUtils;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.event.ActionEvent;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.FileChooser;
import javafx.stage.Modality;
import javafx.stage.Stage;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

@Component
public class DestinationController implements Initializable {
    @Autowired
    private DestinationRepository destinationRepository;
    private Stage destinationFormStage;
    @FXML
    public TableView<DestinationEntity> destinationList;
    @FXML
    public TextField destinationNameTextField;
    @FXML
    public TextArea destinationDescriptionTextField;
    @FXML
    public ListView<String> destinationImagesListView;
    @FXML
    public Button destinationFormButton;

    private boolean isConfigureActionColumn = false;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (!isConfigureActionColumn) {
            configureActionColumn();
            isConfigureActionColumn = true;
        }
        loadAllDestination();
    }

    @FXML
    public void openAddDestinationForm(ActionEvent actionEvent) throws IOException {
        Parent root = GestionVoyageUtils.loadFxml("/gestion_destination/formulaire_destination.fxml");
        destinationFormStage = new Stage();
        destinationFormStage.initModality(Modality.WINDOW_MODAL);

        destinationFormStage.setScene(new Scene(root));
        destinationFormStage.showAndWait();
    }

    @FXML
    public void addDestination(ActionEvent actionEvent) {
        String destinationName = destinationNameTextField.getText();
        String destinationDescription = destinationDescriptionTextField.getText();
        ObservableList<String> images = destinationImagesListView.getItems();
        DestinationEntity destinationEntity = new DestinationEntity(destinationName, destinationDescription, images);
        destinationRepository.save(destinationEntity);
        destinationFormStage.close();
    }

    @FXML
    public void uploadImages(ActionEvent actionEvent) {
        FileChooser fileChooser = new FileChooser();
        fileChooser.setTitle("Select Images");
        fileChooser.getExtensionFilters().add(
                new FileChooser.ExtensionFilter("Image Files", "*.png", "*.jpg", "*.jpeg", "*.gif", "*.bmp"));

        List<File> selectedFiles = fileChooser.showOpenMultipleDialog(destinationImagesListView.getScene().getWindow());

        if (selectedFiles != null && !selectedFiles.isEmpty()) {
            ObservableList<String> imageNames = FXCollections.observableArrayList();
            for (File file : selectedFiles) {
                imageNames.add(file.getPath());
            }
            destinationImagesListView.setItems(imageNames);
            destinationImagesListView.setCellFactory(param -> new ImageListCell());
        }
    }

    /**
     * Configures the action column for the client list.
     */
    private void configureActionColumn() {
        // Create and configure an action column with callbacks for detail, edit, and delete actions.
        TableColumn<DestinationEntity, Void> actionColumn = ActionColumnUtil.create("Action", new ActionColumnUtil.ActionCallback<DestinationEntity>() {
            @Override
            public void onDetail(DestinationEntity item) {
            }

            @Override
            public void onEdit(DestinationEntity item) {
            }

            @Override
            public void onDelete(DestinationEntity item) {
            }
        });

        destinationList.getColumns().add(actionColumn);
    }

    private class ImageListCell extends ListCell<String> {
        private final Button removeButton = new Button("X");

        public ImageListCell() {
            removeButton.setOnAction(event -> {
                getListView().getItems().remove(getItem());
            });
        }

        @Override
        protected void updateItem(String item, boolean empty) {
            super.updateItem(item, empty);

            if (empty || item == null) {
                setGraphic(null);
            } else {
                HBox cellBox = new HBox();
                cellBox.getChildren().addAll(removeButton, new Button(item));
                setGraphic(cellBox);
            }
        }
    }

    public void loadAllDestination() {
        List<DestinationEntity> destinations = destinationRepository.findAll();
        destinationList.getItems().setAll(destinations);
    }
}
