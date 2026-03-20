package com.project;

import com.project.utils.SceneManager;

import javafx.application.Application;
import javafx.stage.Stage;

public class Main extends Application {

    @Override
    public void start(Stage stage) {
        SceneManager.setStage(stage);
        SceneManager.showLoginPage();
    }

    public static void main(String[] args) {
        launch();
    }
}