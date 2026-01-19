package com.example.igc.services;

import android.content.Context;

import androidx.annotation.NonNull;

import com.example.igc.models.Announcement;
import com.example.igc.models.Application;
import com.example.igc.models.Event;
import com.example.igc.models.EventMedia;
import com.example.igc.models.Feedback;
import com.example.igc.models.Member;
import com.example.igc.models.User;
import com.example.igc.utils.Constants;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

import java.util.ArrayList;
import java.util.List;

public class FirebaseDatabaseService {
    private DatabaseReference mDatabase;
    private Context context;

    public FirebaseDatabaseService(Context context) {
        this.context = context;
        mDatabase = FirebaseDatabase.getInstance().getReference();
    }

    // User Operations
    public void getUserData(String userId, UserDataCallback callback) {
        mDatabase.child(Constants.DB_USERS).child(userId)
                .addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        User user = snapshot.getValue(User.class);
                        callback.onUserLoaded(user);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        callback.onError(error.getMessage());
                    }
                });
    }

    // Event Operations
    public void getEvents(EventsCallback callback) {
        mDatabase.child(Constants.DB_EVENTS)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        List<Event> events = new ArrayList<>();
                        for (DataSnapshot eventSnapshot : snapshot.getChildren()) {
                            Event event = eventSnapshot.getValue(Event.class);
                            if (event != null) {
                                event.setEventId(eventSnapshot.getKey());
                                events.add(event);
                            }
                        }
                        callback.onEventsLoaded(events);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        callback.onError(error.getMessage());
                    }
                });
    }

    public void addEvent(Event event, DatabaseCallback callback) {
        String eventId = mDatabase.child(Constants.DB_EVENTS).push().getKey();
        if (eventId != null) {
            event.setEventId(eventId);
            mDatabase.child(Constants.DB_EVENTS).child(eventId).setValue(event)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            callback.onSuccess();
                        } else {
                            callback.onError(task.getException().getMessage());
                        }
                    });
        }
    }

    public void updateEvent(Event event, DatabaseCallback callback) {
        mDatabase.child(Constants.DB_EVENTS).child(event.getEventId()).setValue(event)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(task.getException().getMessage());
                    }
                });
    }

    public void deleteEvent(String eventId, DatabaseCallback callback) {
        mDatabase.child(Constants.DB_EVENTS).child(eventId).removeValue()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(task.getException().getMessage());
                    }
                });
    }

    // Announcement Operations
    public void getAnnouncements(AnnouncementsCallback callback) {
        mDatabase.child(Constants.DB_ANNOUNCEMENTS)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        List<Announcement> announcements = new ArrayList<>();
                        for (DataSnapshot announcementSnapshot : snapshot.getChildren()) {
                            Announcement announcement = announcementSnapshot.getValue(Announcement.class);
                            if (announcement != null) {
                                announcement.setAnnouncementId(announcementSnapshot.getKey());
                                announcements.add(announcement);
                            }
                        }
                        callback.onAnnouncementsLoaded(announcements);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        callback.onError(error.getMessage());
                    }
                });
    }

    // Feedback Operations
    public void submitFeedback(Feedback feedback, DatabaseCallback callback) {
        String feedbackId = mDatabase.child(Constants.DB_FEEDBACK).push().getKey();
        if (feedbackId != null) {
            feedback.setFeedbackId(feedbackId);
            mDatabase.child(Constants.DB_FEEDBACK).child(feedbackId).setValue(feedback)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            callback.onSuccess();
                        } else {
                            callback.onError(task.getException().getMessage());
                        }
                    });
        }
    }

    public void getFeedback(FeedbackCallback callback) {
        mDatabase.child(Constants.DB_FEEDBACK)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        List<Feedback> feedbackList = new ArrayList<>();
                        for (DataSnapshot feedbackSnapshot : snapshot.getChildren()) {
                            Feedback feedback = feedbackSnapshot.getValue(Feedback.class);
                            if (feedback != null) {
                                feedback.setFeedbackId(feedbackSnapshot.getKey());
                                feedbackList.add(feedback);
                            }
                        }
                        callback.onFeedbackLoaded(feedbackList);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        callback.onError(error.getMessage());
                    }
                });
    }

    // Hierarchy Operations
    public void getHierarchy(HierarchyCallback callback) {
        mDatabase.child(Constants.DB_HIERARCHY)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        List<Member> members = new ArrayList<>();
                        for (DataSnapshot memberSnapshot : snapshot.getChildren()) {
                            Member member = memberSnapshot.getValue(Member.class);
                            if (member != null) {
                                member.setMemberId(memberSnapshot.getKey());
                                members.add(member);
                            }
                        }
                        callback.onHierarchyLoaded(members);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        callback.onError(error.getMessage());
                    }
                });
    }

    public void addMember(Member member, DatabaseCallback callback) {
        String memberId = mDatabase.child(Constants.DB_HIERARCHY).push().getKey();
        if (memberId != null) {
            member.setMemberId(memberId);
            mDatabase.child(Constants.DB_HIERARCHY).child(memberId).setValue(member)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            callback.onSuccess();
                        } else {
                            callback.onError(task.getException().getMessage());
                        }
                    });
        }
    }

    public void updateMember(Member member, DatabaseCallback callback) {
        mDatabase.child(Constants.DB_HIERARCHY).child(member.getMemberId()).setValue(member)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(task.getException().getMessage());
                    }
                });
    }

    public void deleteMember(String memberId, DatabaseCallback callback) {
        mDatabase.child(Constants.DB_HIERARCHY).child(memberId).removeValue()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(task.getException().getMessage());
                    }
                });
    }

    // Application Operations
    public void submitApplication(Application application, DatabaseCallback callback) {
        String applicationId = mDatabase.child(Constants.DB_APPLICATIONS).push().getKey();
        if (applicationId != null) {
            application.setApplicationId(applicationId);
            mDatabase.child(Constants.DB_APPLICATIONS).child(applicationId).setValue(application)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            callback.onSuccess();
                        } else {
                            callback.onError(task.getException().getMessage());
                        }
                    });
        }
    }

    public void getApplications(ApplicationsCallback callback) {
        mDatabase.child(Constants.DB_APPLICATIONS)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        List<Application> applications = new ArrayList<>();
                        for (DataSnapshot appSnapshot : snapshot.getChildren()) {
                            Application application = appSnapshot.getValue(Application.class);
                            if (application != null) {
                                application.setApplicationId(appSnapshot.getKey());
                                applications.add(application);
                            }
                        }
                        callback.onApplicationsLoaded(applications);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        callback.onError(error.getMessage());
                    }
                });
    }

    public void updateApplicationStatus(String applicationId, String status, DatabaseCallback callback) {
        mDatabase.child(Constants.DB_APPLICATIONS).child(applicationId).child("status").setValue(status)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(task.getException().getMessage());
                    }
                });
    }

    // Event Media Operations
    public void getEventMedia(String eventId, EventMediaCallback callback) {
        mDatabase.child(Constants.DB_EVENT_MEDIA).child(eventId)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        List<EventMedia> mediaList = new ArrayList<>();
                        for (DataSnapshot mediaSnapshot : snapshot.getChildren()) {
                            EventMedia media = mediaSnapshot.getValue(EventMedia.class);
                            if (media != null) {
                                media.setMediaId(mediaSnapshot.getKey());
                                mediaList.add(media);
                            }
                        }
                        callback.onMediaLoaded(mediaList);
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        callback.onError(error.getMessage());
                    }
                });
    }

    public void addEventMedia(EventMedia media, DatabaseCallback callback) {
        String mediaId = mDatabase.child(Constants.DB_EVENT_MEDIA).child(media.getEventId()).push().getKey();
        if (mediaId != null) {
            media.setMediaId(mediaId);
            mDatabase.child(Constants.DB_EVENT_MEDIA).child(media.getEventId()).child(mediaId).setValue(media)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            callback.onSuccess();
                        } else {
                            callback.onError(task.getException().getMessage());
                        }
                    });
        }
    }

    // Announcement Operations (Admin)
    public void addAnnouncement(Announcement announcement, DatabaseCallback callback) {
        String announcementId = mDatabase.child(Constants.DB_ANNOUNCEMENTS).push().getKey();
        if (announcementId != null) {
            announcement.setAnnouncementId(announcementId);
            mDatabase.child(Constants.DB_ANNOUNCEMENTS).child(announcementId).setValue(announcement)
                    .addOnCompleteListener(task -> {
                        if (task.isSuccessful()) {
                            callback.onSuccess();
                        } else {
                            callback.onError(task.getException().getMessage());
                        }
                    });
        }
    }

    public void updateAnnouncement(Announcement announcement, DatabaseCallback callback) {
        mDatabase.child(Constants.DB_ANNOUNCEMENTS).child(announcement.getAnnouncementId()).setValue(announcement)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(task.getException().getMessage());
                    }
                });
    }

    public void deleteAnnouncement(String announcementId, DatabaseCallback callback) {
        mDatabase.child(Constants.DB_ANNOUNCEMENTS).child(announcementId).removeValue()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        callback.onSuccess();
                    } else {
                        callback.onError(task.getException().getMessage());
                    }
                });
    }

    // Callback Interfaces
    public interface UserDataCallback {
        void onUserLoaded(User user);
        void onError(String error);
    }

    public interface EventsCallback {
        void onEventsLoaded(List<Event> events);
        void onError(String error);
    }

    public interface AnnouncementsCallback {
        void onAnnouncementsLoaded(List<Announcement> announcements);
        void onError(String error);
    }

    public interface HierarchyCallback {
        void onHierarchyLoaded(List<Member> members);
        void onError(String error);
    }

    public interface DatabaseCallback {
        void onSuccess();
        void onError(String error);
    }

    public interface FeedbackCallback {
        void onFeedbackLoaded(List<Feedback> feedbackList);
        void onError(String error);
    }

    public interface ApplicationsCallback {
        void onApplicationsLoaded(List<Application> applications);
        void onError(String error);
    }

    public interface EventMediaCallback {
        void onMediaLoaded(List<EventMedia> mediaList);
        void onError(String error);
    }
}
