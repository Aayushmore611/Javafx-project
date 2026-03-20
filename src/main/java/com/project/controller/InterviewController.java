package com.project.controller;

import com.project.data.MockDatabase;
import com.project.model.Interview;

public class InterviewController {

    public void addInterview(String c, String i, String d, String t) {
        MockDatabase.interviews.add(new Interview(c, i, d, t));
    }
}