package com.project.components;

import javafx.scene.control.Label;
import javafx.scene.layout.VBox;

public class CardView extends VBox {

    public CardView(String title, String value) {

        Label titleLabel = new Label(title);
        Label valueLabel = new Label(value);

        valueLabel.setStyle("-fx-font-size: 20px; -fx-font-weight: bold;");

        this.getChildren().addAll(titleLabel, valueLabel);

        this.setStyle(
            "-fx-background-color: white;" +
            "-fx-padding: 20;" +
            "-fx-background-radius: 10;" +
            "-fx-effect: dropshadow(gaussian, rgba(0,0,0,0.1),10,0,0,4);"
        );
    }
}