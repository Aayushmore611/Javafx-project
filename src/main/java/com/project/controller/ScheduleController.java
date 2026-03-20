package com.project.controller;

import com.project.data.MockDatabase;
import com.project.model.Interview;

import javafx.collections.ObservableList;

public class ScheduleController {

    public ObservableList<Interview> getAllInterviews() {
        return MockDatabase.interviews;
    }

    public void cancelInterview(Interview interview) {
        MockDatabase.interviews.remove(interview);
    }
}