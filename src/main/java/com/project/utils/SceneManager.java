package com.project.utils;

import com.project.ui.DashboardPage;
import com.project.ui.LoginPage;

import javafx.stage.Stage;

public class SceneManager {

    private static Stage stage;

    public static void setStage(Stage s) {
        stage = s;
    }

    public static void showLoginPage() {
        stage.setScene(new LoginPage().getScene());
        stage.setTitle("Login");
        stage.show();
    }

    public static void showDashboard() {
        stage.setScene(new DashboardPage().getScene());
    }
}