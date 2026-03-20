package com.project.ui.pages;

import com.project.data.MockDatabase;
import com.project.model.Notification;

import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.ListView;
import javafx.scene.layout.VBox;

public class NotificationPage {

    public VBox getView() {

        ListView<Notification> list = new ListView<>();
        list.setItems(MockDatabase.notifications);

        list.setCellFactory(param -> new ListCell<>() {
            protected void updateItem(Notification item, boolean empty) {
                super.updateItem(item, empty);
                setText(empty || item == null ? null : item.getMessage());
            }
        });

        return new VBox(10, new Label("Notifications"), list);
    }
}