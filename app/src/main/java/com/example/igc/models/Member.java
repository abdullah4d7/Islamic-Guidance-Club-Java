package com.example.igc.models;

public class Member {
    private String memberId;
    private String name;
    private String role;
    private String contact;
    private String description;
    private String imageUrl;

    public Member() {
        // Default constructor required for Firebase
    }

    public Member(String memberId, String name, String role, String contact, String description, String imageUrl) {
        this.memberId = memberId;
        this.name = name;
        this.role = role;
        this.contact = contact;
        this.description = description;
        this.imageUrl = imageUrl;
    }

    // Getters and Setters
    public String getMemberId() {
        return memberId;
    }

    public void setMemberId(String memberId) {
        this.memberId = memberId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getRole() {
        return role;
    }

    public void setRole(String role) {
        this.role = role;
    }

    public String getContact() {
        return contact;
    }

    public void setContact(String contact) {
        this.contact = contact;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getImageUrl() {
        return imageUrl;
    }

    public void setImageUrl(String imageUrl) {
        this.imageUrl = imageUrl;
    }
}
