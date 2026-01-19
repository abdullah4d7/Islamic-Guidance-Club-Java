package com.example.igc.models;

public class Feedback {
    private String feedbackId;
    private String userId;
    private String message;
    private String timestamp;
    private String type; // "feedback" or "suggestion"

    public Feedback() {
        // Default constructor required for Firebase
    }

    public Feedback(String feedbackId, String userId, String message, String timestamp, String type) {
        this.feedbackId = feedbackId;
        this.userId = userId;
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
