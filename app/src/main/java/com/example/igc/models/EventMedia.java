package com.example.igc.models;

public class EventMedia {
    private String mediaId;
    private String eventId;
    private String mediaUrl;
    private String mediaType; // "image" or "video"
    private String caption;
    private String timestamp;

    public EventMedia() {
        // Default constructor required for Firebase
    }

    public EventMedia(String mediaId, String eventId, String mediaUrl, String mediaType,
                     String caption, String timestamp) {
        this.mediaId = mediaId;
        this.eventId = eventId;
        this.mediaUrl = mediaUrl;
        this.mediaType = mediaType;
        this.caption = caption;
        this.timestamp = timestamp;
    }

    // Getters and Setters
    public String getMediaId() {
        return mediaId;
    }

    public void setMediaId(String mediaId) {
        this.mediaId = mediaId;
    }

    public String getEventId() {
        return eventId;
    }

    public void setEventId(String eventId) {
        this.eventId = eventId;
    }

    public String getMediaUrl() {
        return mediaUrl;
    }

    public void setMediaUrl(String mediaUrl) {
        this.mediaUrl = mediaUrl;
    }

    public String getMediaType() {
        return mediaType;
    }

    public void setMediaType(String mediaType) {
        this.mediaType = mediaType;
    }

    public String getCaption() {
        return caption;
    }

    public void setCaption(String caption) {
        this.caption = caption;
    }

    public String getTimestamp() {
        return timestamp;
    }

    public void setTimestamp(String timestamp) {
        this.timestamp = timestamp;
    }
}
