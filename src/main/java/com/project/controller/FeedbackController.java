package com.project.controller;

import com.project.data.MockDatabase;
import com.project.model.Feedback;

import javafx.collections.ObservableList;

public class FeedbackController {

    public ObservableList<Feedback> getAllFeedback() {
        return MockDatabase.feedbackList;
    }

    public void addFeedback(String candidate, String interviewer, String rating, String comment) {
        MockDatabase.feedbackList.add(
            new Feedback(candidate, interviewer, rating, comment)
        );
    }
}