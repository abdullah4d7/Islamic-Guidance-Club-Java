package com.example.igc.models;

import java.util.Date;

public class Event {
    private String eventId;
    private String title;
    private String description;
    private String date;
    private String status; // "upcoming" or "past"
    private String imageUrl;

    public Event() {
        // Default constructor required for Firebase
    }

    public Event(String eventId, String title, String description, String date, String status, String imageUrl) {
        this.eventId = eventId;
        this.title = title;
        this.description = description;
        this.date = date;
        this.status = status;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters
    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getDate() {
        return date;
    }

    public void setDate(String date) {
        this.date = date;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
