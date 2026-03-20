package com.project.ui.pages;

import com.project.data.MockDatabase;
import com.project.model.Interview;

import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.layout.VBox;

public class SchedulePage {

    public VBox getView() {

        TableView<Interview> table = new TableView<>();

        TableColumn<Interview, String> c1 = new TableColumn<>("Candidate");
        c1.setCellValueFactory(new PropertyValueFactory<>("candidate"));

        TableColumn<Interview, String> c2 = new TableColumn<>("Interviewer");
        c2.setCellValueFactory(new PropertyValueFactory<>("interviewer"));

        TableColumn<Interview, String> c3 = new TableColumn<>("Date");
        c3.setCellValueFactory(new PropertyValueFactory<>("date"));

        TableColumn<Interview, String> c4 = new TableColumn<>("Time");
        c4.setCellValueFactory(new PropertyValueFactory<>("time"));

        table.getColumns().addAll(c1, c2, c3, c4);
        table.setItems(MockDatabase.interviews);

        return new VBox(table);
    }
}