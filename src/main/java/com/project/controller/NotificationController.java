package com.project.controller;

import com.project.data.MockDatabase;
import com.project.model.Notification;

import javafx.collections.ObservableList;

public class NotificationController {

    public ObservableList<Notification> getAllNotifications() {
        return MockDatabase.notifications;
    }

    public void addNotification(String message) {
        MockDatabase.notifications.add(new Notification(message));
    }

    public void clearNotifications() {
        MockDatabase.notifications.clear();
    }
}