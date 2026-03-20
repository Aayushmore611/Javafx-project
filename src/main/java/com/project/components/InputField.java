package com.project.components;

import javafx.scene.control.TextField;

public class InputField extends TextField {

    public InputField(String placeholder) {
        super();
        this.setPromptText(placeholder);

        this.setStyle(
            "-fx-background-radius: 8;" +
            "-fx-border-radius: 8;" +
            "-fx-padding: 8;"
        );
    }
}