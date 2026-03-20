package com.project.data;

import com.project.model.Feedback;
import com.project.model.Interview;
import com.project.model.Notification;
import com.project.model.User;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

public class MockDatabase {

    // ✅ USERS
    public static ObservableList<User> users =
            FXCollections.observableArrayList();

    // ✅ INTERVIEWS
    public static ObservableList<Interview> interviews =
            FXCollections.observableArrayList();

    // ✅ FEEDBACK
    public static ObservableList<Feedback> feedbackList =
            FXCollections.observableArrayList();

    // ✅ NOTIFICATIONS
    public static ObservableList<Notification> notifications =
            FXCollections.observableArrayList();

    // 🔥 Dummy Data (optional but useful)
    static {
        users.add(new User("Admin", "admin", "1234"));

        interviews.add(new Interview("Aayush", "John", "20-03-2026", "5 PM"));

        feedbackList.add(new Feedback("Aayush", "John", "5/5", "Excellent"));

        notifications.add(new Notification("Interview Scheduled"));
    }
}