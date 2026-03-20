package com.project.ui;

import com.project.utils.SceneManager;

import javafx.geometry.Pos;
import javafx.scene.Scene;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;
import javafx.scene.text.Font;
import javafx.scene.text.Text;

public class LoginPage {

    public Scene getScene() {

        VBox root = new VBox(15);
        root.setAlignment(Pos.CENTER);
        root.setStyle("-fx-background-color: linear-gradient(to right, #667eea, #764ba2);");

        VBox card = new VBox(10);
        card.setAlignment(Pos.CENTER);
        card.setStyle("-fx-background-color: white; -fx-padding:30; -fx-background-radius:15;");
        card.setMaxWidth(300);

        Text title = new Text("Welcome Back");
        title.setFont(Font.font(20));

        TextField email = new TextField();
        email.setPromptText("Email");

        PasswordField pass = new PasswordField();
        pass.setPromptText("Password");

        Label msg = new Label();

        Button login = new Button("Login");
        login.setStyle("-fx-background-color:#667eea; -fx-text-fill:white; -fx-background-radius:10;");

        Button signup = new Button("Signup");
        signup.setStyle("-fx-background-color:transparent; -fx-text-fill:#667eea;");

        login.setOnAction(e -> {
            if (email.getText().equals("admin") && pass.getText().equals("1234")) {
                SceneManager.showDashboard();
            } else {
                msg.setText("Invalid Login");
            }
        });

        signup.setOnAction(e -> {
            msg.setText("Signup feature coming soon");
        });

        card.getChildren().addAll(title, email, pass, login, signup, msg);
        root.getChildren().add(card);

        return new Scene(root, 900, 600);
    }
}