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
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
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
    public Label formLabel;
    @FXML
    public TextField destinationNameTextField;
    @FXML
    public TextArea destinationDescriptionTextField;
    @FXML
    public ListView<String> destinationImagesListView;
    @FXML
    public Button destinationFormButton;
    @FXML
    private ImageView imageCarousel;
    @FXML
    public Label detailNomDestination;
    @FXML
    public Label detailDescriptionDestination;
    private int currentImageIndex = 0;
    private String[] images;

    private boolean isConfigureActionColumn = false;
    private DestinationEntity destinationToEdit = null; // Track the destination to be edited.

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        if (!isConfigureActionColumn) {
            configureActionColumn();
            isConfigureActionColumn = true;
        }
        loadAllDestinations();
    }

    @FXML
    public void openDestinationForm(ActionEvent actionEvent) throws IOException {
        destinationToEdit = null; // Reset the destination to edit.
        initForm("Ajouter", null);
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

    @FXML
    public void handleDestinationFormButton(ActionEvent actionEvent) {
        if (destinationToEdit != null) {
            updateDestination();
        } else {
            addDestination();
        }
    }

    private void initForm(String title, DestinationEntity destination) {
        try {
            // Load the destination form FXML file.
            Parent root = GestionVoyageUtils.loadFxml("/gestion_destination/formulaire_destination.fxml");

            // Create a new stage for the destination form.
            destinationFormStage = new Stage();
            destinationFormStage.initModality(Modality.WINDOW_MODAL);
            destinationFormStage.initOwner(destinationList.getScene().getWindow());

            // Set the stage title and form label.
            destinationFormStage.setTitle(title + " une Destination");
            formLabel.setText(title + " une Destination");
            destinationFormButton.setText(title);

            if (destination != null) {
                // If updating, populate the form with the destination's data.
                destinationToEdit = destination;
                fillDestinationFormFields(destination);
            } else {
                // If adding, clear the form fields.
                clearFormFields();
            }

            // Set the scene and show the stage.
            destinationFormStage.setScene(new Scene(root));
            destinationFormStage.showAndWait();
            loadAllDestinations();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private void fillDestinationFormFields(DestinationEntity destination) {
        destinationNameTextField.setText(destination.getNom());
        destinationDescriptionTextField.setText(destination.getDescription());
        // Populate the image list view.
        ObservableList<String> images = FXCollections.observableArrayList(destination.getImages());
        destinationImagesListView.setItems(images);
        destinationImagesListView.setCellFactory(param -> new ImageListCell());
    }

    private void clearFormFields() {
        destinationNameTextField.clear();
        destinationDescriptionTextField.clear();
        destinationImagesListView.getItems().clear();
    }

    private void addDestination() {
        // Get values from form fields.
        String name = destinationNameTextField.getText();
        String description = destinationDescriptionTextField.getText();
        List<String> images = destinationImagesListView.getItems();

        // Create a new destination entity and save it to the database.
        DestinationEntity newDestination = new DestinationEntity(name, description, images);
        destinationRepository.save(newDestination);

        // Clear form fields and close the stage.
        clearFormFields();
        destinationFormStage.close();
    }

    private void updateDestination() {
        if (destinationToEdit != null) {
            // Get values from form fields.
            String name = destinationNameTextField.getText();
            String description = destinationDescriptionTextField.getText();
            List<String> images = destinationImagesListView.getItems();

            // Update the destination entity with new values and save it to the database.
            destinationToEdit.setNom(name);
            destinationToEdit.setDescription(description);
            destinationToEdit.setImages(images);

            destinationRepository.save(destinationToEdit);

            // Clear form fields and close the stage.
            clearFormFields();
            destinationFormStage.close();
            destinationToEdit = null; // Reset the destination to edit.
        }
    }

    private void configureActionColumn() {
        // Create and configure an action column with callbacks.
        TableColumn<DestinationEntity, Void> actionColumn = ActionColumnUtil.create("Action", new ActionColumnUtil.ActionCallback<DestinationEntity>() {
            @Override
            public void onDetail(DestinationEntity item) {
                viewDestinationDetails(item);
            }

            @Override
            public void onEdit(DestinationEntity item) {
                initForm("Modifier", item);
            }

            @Override
            public void onDelete(DestinationEntity item) {
                deleteDestination(item);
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

    private void deleteDestination(DestinationEntity destinationEntity) {
        destinationRepository.delete(destinationEntity);
        loadAllDestinations();
    }

    private void loadAllDestinations() {
        List<DestinationEntity> destinations = destinationRepository.findAll();
        destinationList.getItems().setAll(destinations);
    }

    private void viewDestinationDetails(DestinationEntity destinationEntity) {
        try {
            // Load the destination image carousel FXML file.
            Parent root = GestionVoyageUtils.loadFxml("/gestion_destination/detail_destination.fxml");

            // Create a new stage for the image carousel.
            Stage imageCarouselStage = new Stage();
            imageCarouselStage.initModality(Modality.WINDOW_MODAL);
            imageCarouselStage.initOwner(destinationList.getScene().getWindow());

            // Set the stage title.
            imageCarouselStage.setTitle("Destination Images");
            detailNomDestination.setText(destinationEntity.getNom());
            detailDescriptionDestination.setText(destinationEntity.getDescription());
            // Get the controller and pass the destination images to it.
            String[] destinationImages = destinationEntity.getImages().toArray(new String[0]);
            initialize(destinationImages);
            imageCarouselStage.setOnCloseRequest(event -> {
                currentImageIndex = 0;
            });
            // Set the scene and show the stage.
            imageCarouselStage.setScene(new Scene(root));
            imageCarouselStage.showAndWait();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void initialize(String[] images) {
        this.images = images;
        showImage(currentImageIndex);
    }

    @FXML
    public void showNextImage() {
        currentImageIndex = (currentImageIndex + 1) % images.length;
        showImage(currentImageIndex);
    }

    @FXML
    public void showPreviousImage() {
        currentImageIndex = (currentImageIndex - 1 + images.length) % images.length;
        showImage(currentImageIndex);
    }

    private void showImage(int index) {
        if (images != null && images.length > 0) {
            Image image = new Image("file:" + images[index]); // Load image from file
            imageCarousel.setImage(image);
        }
    }
}
