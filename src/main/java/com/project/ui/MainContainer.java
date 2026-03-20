package com.project.ui;

import javafx.scene.layout.BorderPane;

public class MainContainer {

    private static BorderPane root = new BorderPane();

    public static BorderPane getRoot() {
        return root;
    }

    public static void setPage(javafx.scene.Node node) {
        root.setCenter(node);
    }
}