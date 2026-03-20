package com.project.service;

import com.project.data.MockDatabase;
import com.project.model.Interview;

public class InterviewService {

    public void addInterview(Interview interview) {
        MockDatabase.interviews.add(interview);
    }

    public void cancelInterview(Interview interview) {
        MockDatabase.interviews.remove(interview);
    }

    public void completeInterview(Interview interview) {
        interview.setStatus("Completed");
    }
}