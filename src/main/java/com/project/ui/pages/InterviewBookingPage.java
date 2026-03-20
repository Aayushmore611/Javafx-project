package com.project.ui.pages;

import com.project.controller.InterviewController;

import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.TextField;
import javafx.scene.layout.VBox;

public class InterviewBookingPage {

    public VBox getView() {

        VBox root = new VBox(10);

        TextField c = new TextField();
        c.setPromptText("Candidate");

        TextField i = new TextField();
        i.setPromptText("Interviewer");

        TextField d = new TextField();
        d.setPromptText("Date");

        TextField t = new TextField();
        t.setPromptText("Time");

        Label msg = new Label();

        Button btn = new Button("Book");

        InterviewController controller = new InterviewController();

        btn.setOnAction(e -> {
            controller.addInterview(c.getText(), i.getText(), d.getText(), t.getText());
            msg.setText("Booked");
        });

        root.getChildren().addAll(c, i, d, t, btn, msg);

        return root;
    }
}