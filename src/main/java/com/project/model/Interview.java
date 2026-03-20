package com.project.model;

public class Interview {

    private String candidate;
    private String interviewer;
    private String date;
    private String time;
    private String status; // ✅ ADD THIS

    public Interview(String c, String i, String d, String t) {
        this.candidate = c;
        this.interviewer = i;
        this.date = d;
        this.time = t;
        this.status = "Scheduled"; // default
    }

    public String getCandidate() { return candidate; }
    public String getInterviewer() { return interviewer; }
    public String getDate() { return date; }
    public String getTime() { return time; }
    public String getStatus() { return status; }

    // ✅ REQUIRED
    public void setStatus(String status) {
        this.status = status;
    }
}