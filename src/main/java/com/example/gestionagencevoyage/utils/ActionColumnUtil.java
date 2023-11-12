package com.example.gestionagencevoyage.utils;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableCell;
import javafx.scene.control.Button;
import javafx.scene.layout.HBox;

public class ActionColumnUtil<T> {

    public static <T> TableColumn<T, Void> create(String columnName, ActionCallback<T> callback) {
        TableColumn<T, Void> actionColumn = new TableColumn<>(columnName);
        actionColumn.setSortable(false);
        actionColumn.setPrefWidth(200);
        actionColumn.setCellFactory(param -> new TableCell<T, Void>() {
            final Button detailButton = new Button("Détail");
            final Button editButton = new Button("Modifier");
            final Button deleteButton = new Button("Supprimer");

            {
                detailButton.setOnAction(event -> callback.onDetail(getTableView().getItems().get(getIndex())));
                editButton.setOnAction(event -> callback.onEdit(getTableView().getItems().get(getIndex())));
                deleteButton.setOnAction(event -> callback.onDelete(getTableView().getItems().get(getIndex())));
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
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

        return actionColumn;
    }

    public interface ActionCallback<T> {
        void onDetail(T item);
        void onEdit(T item);
        void onDelete(T item);
    }
}
