package com.project.service;

import com.project.data.MockDatabase;
import com.project.model.Feedback;

public class FeedbackService {

    public void addFeedback(String candidate, String interviewer, String rating, String comment) {

        Feedback feedback = new Feedback(candidate, interviewer, rating, comment);
        MockDatabase.feedbackList.add(feedback);
    }
}