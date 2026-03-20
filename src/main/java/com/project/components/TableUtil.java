package com.project.components;

import javafx.scene.control.TableColumn;
import javafx.scene.control.cell.PropertyValueFactory;

public class TableUtil {

    public static <T> TableColumn<T, String> createColumn(String title, String property) {

        TableColumn<T, String> column = new TableColumn<>(title);
        column.setCellValueFactory(new PropertyValueFactory<>(property));
        column.setPrefWidth(150);

        return column;
    }
}