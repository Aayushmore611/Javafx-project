package com.project.ui;

import com.project.ui.pages.FeedbackPage;
import com.project.ui.pages.HomePage;
import com.project.ui.pages.InterviewBookingPage;
import com.project.ui.pages.ProfilePage;
import com.project.ui.pages.SchedulePage;

import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.layout.VBox;

public class Sidebar {

    public VBox getView() {

        VBox menu = new VBox(15);
        menu.setPadding(new Insets(20));
        menu.setStyle("-fx-background-color:#1e293b;");
        menu.setPrefWidth(200);

        Button home = createButton("Dashboard");
        Button book = createButton("Book Interview");
        Button schedule = createButton("Schedule");
        Button feedback = createButton("Feedback");
        Button profile = createButton("Profile");

        home.setOnAction(e -> MainContainer.setPage(new HomePage().getView()));
        book.setOnAction(e -> MainContainer.setPage(new InterviewBookingPage().getView()));
        schedule.setOnAction(e -> MainContainer.setPage(new SchedulePage().getView()));
        feedback.setOnAction(e -> MainContainer.setPage(new FeedbackPage().getView()));
        profile.setOnAction(e -> MainContainer.setPage(new ProfilePage().getView()));

        menu.getChildren().addAll(home, book, schedule, feedback, profile);

        return menu;
    }

    private Button createButton(String text) {
        Button btn = new Button(text);
        btn.setPrefWidth(160);
        btn.setStyle(
            "-fx-background-color: transparent;" +
            "-fx-text-fill: white;" +
            "-fx-font-size:14;" +
            "-fx-alignment: CENTER_LEFT;"
        );

        btn.setOnMouseEntered(e -> btn.setStyle(
            "-fx-background-color:#334155; -fx-text-fill:white; -fx-alignment:CENTER_LEFT;"
        ));

        btn.setOnMouseExited(e -> btn.setStyle(
            "-fx-background-color: transparent; -fx-text-fill:white; -fx-alignment:CENTER_LEFT;"
        ));

        return btn;
    }
}