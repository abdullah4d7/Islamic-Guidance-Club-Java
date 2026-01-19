package com.example.igc.models;

public class Announcement {
    private String announcementId;
    private String title;
    private String message;
    private String timestamp;
    private String author;

    public Announcement() {
        // Default constructor required for Firebase
    }

    public Announcement(String announcementId, String title, String message, String timestamp, String author) {
        this.announcementId = announcementId;
        this.title = title;
        this.message = message;
        this.timestamp = timestamp;
        this.author = author;
    }

    // Getters and Setters
    public String getAnnouncementId() {
        return announcementId;
    }

    public void setAnnouncementId(String announcementId) {
        this.announcementId = announcementId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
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

    public String getAuthor() {
        return author;
    }

    public void setAuthor(String author) {
        this.author = author;
    }
}
