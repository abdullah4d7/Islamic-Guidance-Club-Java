package com.example.igc.services;

import android.content.Context;

import androidx.annotation.NonNull;

import com.example.igc.models.Announcement;
import com.example.igc.models.Event;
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
}
