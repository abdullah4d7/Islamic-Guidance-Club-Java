package com.example.igc.utils;

public class Constants {
    // Firebase Database References
    public static final String DB_USERS = "Users";
    public static final String DB_EVENTS = "Events";
    public static final String DB_ANNOUNCEMENTS = "Announcements";
    public static final String DB_FEEDBACK = "Feedback";
    public static final String DB_HIERARCHY = "Hierarchy";
    public static final String DB_APPLICATIONS = "Applications";
    public static final String DB_EVENT_MEDIA = "EventMedia";

    // User Roles
    public static final String ROLE_USER = "user";
    public static final String ROLE_ADMIN = "admin";

    // Event Status
    public static final String STATUS_UPCOMING = "upcoming";
    public static final String STATUS_PAST = "past";

    // Application Status
    public static final String STATUS_PENDING = "pending";
    public static final String STATUS_APPROVED = "approved";
    public static final String STATUS_REJECTED = "rejected";

    // Feedback Types
    public static final String TYPE_FEEDBACK = "feedback";
    public static final String TYPE_SUGGESTION = "suggestion";

    // Media Types
    public static final String MEDIA_IMAGE = "image";
    public static final String MEDIA_VIDEO = "video";

    // Shared Preferences
    public static final String PREF_NAME = "IGC_Prefs";
    public static final String PREF_USER_ID = "user_id";
    public static final String PREF_USER_NAME = "user_name";
    public static final String PREF_USER_EMAIL = "user_email";
    public static final String PREF_USER_ROLE = "user_role";
    public static final String PREF_IS_LOGGED_IN = "is_logged_in";

    // Email Pattern - L1*##@@@@####@ucp.edu.pk
    // L1  -> fixed prefix
    // *   -> F (Fall) or S (Spring)
    // ##  -> 2 digits (0-9)
    // @@@@ -> 4 uppercase letters (A-Z)
    // #### -> 4 digits (0-9)
    // Case-insensitive to avoid rejecting valid lowercase input from keyboard
    public static final String EMAIL_PATTERN = "(?i)^L1(F|S)[0-9]{2}[A-Z]{4}[0-9]{4}@ucp\\.edu\\.pk$";

    // Password Pattern
    public static final String PASSWORD_PATTERN = "^(?=.*[a-z])(?=.*[A-Z])(?=.*\\d)(?=.*[@$!%*?&])[A-Za-z\\d@$!%*?&]{8,}$";
}
