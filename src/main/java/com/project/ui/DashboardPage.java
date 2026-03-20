package com.project.ui;

import com.project.ui.pages.HomePage;

import javafx.geometry.Insets;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.HBox;

public class DashboardPage {

    public Scene getScene() {

        BorderPane root = MainContainer.getRoot();

        // Sidebar
        root.setLeft(new Sidebar().getView());

        // Top Bar
        HBox topBar = new HBox();
        topBar.setPadding(new Insets(15));
        topBar.setStyle("-fx-background-color:white;");

        Label title = new Label("Interview Management System");
        title.setStyle("-fx-font-size:18; -fx-font-weight:bold;");

        topBar.getChildren().add(title);

        root.setTop(topBar);

        // Default Page
        root.setCenter(new HomePage().getView());

        return new Scene(root, 1000, 600);
    }
}