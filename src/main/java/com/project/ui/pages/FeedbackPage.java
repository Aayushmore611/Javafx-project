package com.project.ui.pages;

import javafx.scene.layout.VBox;
import javafx.scene.control.*;
import javafx.scene.control.cell.PropertyValueFactory;
import com.project.data.MockDatabase;
import com.project.model.Feedback;

public class FeedbackPage {

    public VBox getView() {

        TableView<Feedback> table = new TableView<>();

        TableColumn<Feedback, String> c1 = new TableColumn<>("Candidate");
        c1.setCellValueFactory(new PropertyValueFactory<>("candidate"));

        TableColumn<Feedback, String> c2 = new TableColumn<>("Interviewer");
        c2.setCellValueFactory(new PropertyValueFactory<>("interviewer"));

        TableColumn<Feedback, String> c3 = new TableColumn<>("Rating");
        c3.setCellValueFactory(new PropertyValueFactory<>("rating"));

        TableColumn<Feedback, String> c4 = new TableColumn<>("Comment");
        c4.setCellValueFactory(new PropertyValueFactory<>("comment"));

        table.getColumns().addAll(c1, c2, c3, c4);
        table.setItems(MockDatabase.feedbackList);

        VBox root = new VBox(10, table);
        root.setStyle("-fx-padding:20;");

        return root;
    }
}