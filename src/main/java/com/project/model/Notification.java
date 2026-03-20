package com.project.model;

public class Notification {

    private String message;
    private String date;

    public Notification(String message) {
        this.message = message;
        this.date = java.time.LocalDate.now().toString();
    }

    public String getMessage() { return message; }
    public String getDate() { return date; }
}