package com.project.controller;

import com.project.data.MockDatabase;

public class DashboardController {

    public int getTotalInterviews() {
        return MockDatabase.interviews.size();
    }

    public int getFeedbackCount() {
        return MockDatabase.feedbackList.size();
    }

    public int getNotificationCount() {
        return MockDatabase.notifications.size();
    }
}