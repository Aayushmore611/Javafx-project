package com.project.ui.pages;

import javafx.scene.control.Label;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;

public class HomePage {

    public VBox getView() {

        VBox root = new VBox(20);
        root.setStyle("-fx-padding:20; -fx-background-color:#f1f5f9;");

        HBox cards = new HBox(20);

        cards.getChildren().addAll(
            createCard("Total Interviews", "10"),
            createCard("Completed", "5"),
            createCard("Pending", "5")
        );

        root.getChildren().add(cards);

        return root;
    }

    private VBox createCard(String title, String value) {
        VBox card = new VBox(10);
        card.setStyle(
            "-fx-background-color:white;" +
            "-fx-padding:20;" +
            "-fx-background-radius:10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1),10,0,0,5);"
        );

        Label t = new Label(title);
        Label v = new Label(value);
        v.setStyle("-fx-font-size:20; -fx-font-weight:bold;");

        card.getChildren().addAll(t, v);
        return card;
    }
}