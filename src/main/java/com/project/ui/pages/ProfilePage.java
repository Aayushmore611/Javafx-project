package com.project.ui.pages;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class ProfilePage {

    public VBox getView() {

        VBox root = new VBox(10);
        root.setStyle("-fx-padding:20;");

        TextField name = new TextField("User");
        TextField email = new TextField("user@gmail.com");

        Button update = new Button("Update");

        Label msg = new Label();

        update.setOnAction(e -> msg.setText("Profile Updated"));

        root.getChildren().addAll(new Label("Profile"), name, email, update, msg);

        return root;
    }
}