package com.project.model;

public class Feedback {

    private String candidate;
    private String interviewer;
    private String rating;
    private String comment;

    public Feedback(String c, String i, String r, String cm) {
        this.candidate = c;
        this.interviewer = i;
        this.rating = r;
        this.comment = cm;
    }

    public String getCandidate() { return candidate; }
    public String getInterviewer() { return interviewer; }
    public String getRating() { return rating; }
    public String getComment() { return comment; }
}