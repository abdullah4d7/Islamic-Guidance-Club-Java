package com.example.igc.models;

public class Application {
    private String applicationId;
    private String userId;
    private String userName;
    private String userEmail;
    private String position; // "volunteer" or specific hierarchy position
    private String message;
    private String timestamp;
    private String status; // "pending", "approved", "rejected"

    public Application() {
        // Default constructor required for Firebase
    }

    public Application(String applicationId, String userId, String userName, String userEmail,
                      String position, String message, String timestamp, String status) {
        this.applicationId = applicationId;
        this.userId = userId;
        this.userName = userName;
        this.userEmail = userEmail;
        this.position = position;
        this.message = message;
        this.timestamp = timestamp;
        this.status = status;
    }

    // Getters and Setters
    public String getApplicationId() {
        return applicationId;
    }

    public void setApplicationId(String applicationId) {
        this.applicationId = applicationId;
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

    public String getPosition() {
        return position;
    }

    public void setPosition(String position) {
        this.position = position;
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

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}
