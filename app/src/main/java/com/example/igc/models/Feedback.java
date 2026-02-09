package com.example.igc.models;

public class Feedback {
    private String feedbackId;
    private String userId;
    private String userName;
    private String userEmail;
    private String message;
    private String timestamp;
    private String type; // "feedback" or "suggestion"

    public Feedback() {
        // Default constructor required for Firebase
    }

    public Feedback(String feedbackId, String userId, String userName, String userEmail, String message, String timestamp, String type) {
        this.feedbackId = feedbackId;
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.message = message;
        this.timestamp = timestamp;
        this.type = type;
    }

    // Getters and Setters
    public String getFeedbackId() {
        return feedbackId;
    }

    public void setFeedbackId(String feedbackId) {
        this.feedbackId = feedbackId;
    }

    public String getUserId() {
        return userId;
    }

    public void setUserId(String userId) {
        this.userId = userId;
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName;
    }

    public String getUserEmail() {
        return userEmail;
    }

    public void setUserEmail(String userEmail) {
        this.userEmail = userEmail;
    }

    public String getMessage() {
        return message;
    }

    public void setMessage(String message) {
        this.message = message;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }
}
