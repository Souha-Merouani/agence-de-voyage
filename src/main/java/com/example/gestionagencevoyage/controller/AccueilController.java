package com.example.gestionagencevoyage.controller;

import com.example.gestionagencevoyage.entity.DestinationEntity;
import com.example.gestionagencevoyage.repository.DestinationRepository;
import javafx.fxml.FXML;
import javafx.fxml.Initializable;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseEvent;
import javafx.scene.layout.*;
import javafx.scene.paint.Color;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.net.URL;
import java.util.List;
import java.util.ResourceBundle;

@Component
public class AccueilController implements Initializable {

    @Autowired
    private DestinationRepository destinationRepository;
    @FXML
    private VBox destinationCardsContainer;

    @Override
    public void initialize(URL location, ResourceBundle resources) {
        // Fetch the list of destinations
        List<DestinationEntity> destinations = destinationRepository.findAll();

        // Dynamically generate and add destination cards to the VBox
        destinationCardsContainer.setSpacing(10);

        for (DestinationEntity destination : destinations) {
            HBox destinationCard = createDestinationCard(destination);
            destinationCard.setFocusTraversable(true);
            destinationCardsContainer.getChildren().add(destinationCard);
        }
    }

    private HBox createDestinationCard(DestinationEntity destination) {
        // Create an HBox for the destination card
        HBox card = new HBox(20); // Adjust spacing as needed

        // Create an ImageView for the destination image
        String imagePath = destination.getImages().get(0);
        ImageView imageView = new ImageView(new Image("file:" + imagePath)); // Assuming imagePath is the path to the image
        imageView.setFitWidth(150); // Adjust width as needed
        imageView.setFitHeight(150); // Adjust height as needed

        // Create a VBox for the title and description
        VBox detailsBox = new VBox(10); // Adjust spacing as needed

        // Create Labels for title and description
        Label titleLabel = new Label(destination.getNom());
        titleLabel.setStyle("-fx-font-weight: bold; -fx-font-size: 18;");
        Label descriptionLabel = new Label(destination.getDescription());
        // Create Labels for other details
        Label countryLabel = new Label("Pays: " + destination.getPays() + " | " + "Région: " + destination.getRegion());
        Label datesLabel = new Label("Dates du: " + destination.getDateDebut() + " au " + destination.getDateFin());
        Label capacityLabel = new Label("Capacité: " + destination.getCapacite() + " | " + "Places disponibles: " + destination.getPlacesDisponibles());
        Label priceLabel = new Label("Prix par personne: " + destination.getPrixParPersonne() + " $");

        // Create a Button
        Button detailsButton = new Button("Details");
        detailsButton.setOnAction(event -> handleDetailsButton(destination)); // Set the method to be called

        // Add labels and button to the VBox
        detailsBox.getChildren().addAll(titleLabel, descriptionLabel, countryLabel, datesLabel, capacityLabel, priceLabel, detailsButton);


        // Add ImageView and VBox to the HBox
        card.getChildren().addAll(imageView, detailsBox);

        // Set padding between each card
        card.setPadding(new Insets(10)); // Adjust padding as needed

        // Add hover effect - Border
        Border originalBorder = card.getBorder();
        Border hoverBorder = new Border(new javafx.scene.layout.BorderStroke(
                Color.GRAY,
                BorderStrokeStyle.SOLID,
                CornerRadii.EMPTY,
                new BorderWidths(1), // Adjust border width as needed
                Insets.EMPTY
        ));

        card.addEventFilter(MouseEvent.MOUSE_ENTERED, event -> card.setBorder(hoverBorder));
        card.addEventFilter(MouseEvent.MOUSE_EXITED, event -> card.setBorder(originalBorder));


        return card;
    }

    // The method to be called when the button is clicked
    private void handleDetailsButton(DestinationEntity destination) {
        // Implement the logic to handle the button click
        System.out.println("Button clicked for destination: " + destination);
        // Add your logic here, such as opening a new window, displaying more details, etc.
    }

}
