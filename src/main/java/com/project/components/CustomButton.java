package com.project.components;

import javafx.scene.control.Button;

public class CustomButton extends Button {

    public CustomButton(String text) {
        super(text);

        this.setStyle(
            "-fx-background-color: #3b82f6;" +
            "-fx-text-fill: white;" +
            "-fx-background-radius: 8;" +
            "-fx-padding: 8 15;"
        );

        this.setOnMouseEntered(e ->
            this.setStyle(
                "-fx-background-color: #2563eb;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 8 15;"
            )
        );

        this.setOnMouseExited(e ->
            this.setStyle(
                "-fx-background-color: #3b82f6;" +
                "-fx-text-fill: white;" +
                "-fx-background-radius: 8;" +
                "-fx-padding: 8 15;"
            )
        );
    }
}