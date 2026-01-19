package com.example.igc.services;

import android.content.Context;
import android.os.AsyncTask;

import com.example.igc.database.DatabaseHelper;
import com.example.igc.models.Announcement;
import com.example.igc.models.Event;
import com.example.igc.models.Member;

import java.util.List;

public class SyncService {
    private DatabaseHelper dbHelper;
    private FirebaseDatabaseService firebaseService;

    public SyncService(Context context) {
        this.dbHelper = new DatabaseHelper(context);
        this.firebaseService = new FirebaseDatabaseService(context);
    }

    public void syncAllData() {
        syncEvents();
        syncAnnouncements();
        syncHierarchy();
    }

    private void syncEvents() {
        firebaseService.getEvents(new FirebaseDatabaseService.EventsCallback() {
            @Override
            public void onEventsLoaded(List<Event> events) {
                new AsyncTask<Void, Void, Void>() {
                    @Override
                    protected Void doInBackground(Void... voids) {
                        for (Event event : events) {
                            dbHelper.saveEvent(event);
                        }
                        return null;
                    }
                }.execute();
            }

            @Override
            public void onError(String error) {
                // Handle error - offline data will be used
            }
        });
    }

    private void syncAnnouncements() {
        firebaseService.getAnnouncements(new FirebaseDatabaseService.AnnouncementsCallback() {
            @Override
            public void onAnnouncementsLoaded(List<Announcement> announcements) {
                new AsyncTask<Void, Void, Void>() {
                    @Override
                    protected Void doInBackground(Void... voids) {
                        for (Announcement announcement : announcements) {
                            dbHelper.saveAnnouncement(announcement);
                        }
                        return null;
                    }
                }.execute();
            }

            @Override
            public void onError(String error) {
                // Handle error - offline data will be used
            }
        });
    }

    private void syncHierarchy() {
        firebaseService.getHierarchy(new FirebaseDatabaseService.HierarchyCallback() {
            @Override
            public void onHierarchyLoaded(List<Member> members) {
                new AsyncTask<Void, Void, Void>() {
                    @Override
                    protected Void doInBackground(Void... voids) {
                        for (Member member : members) {
                            dbHelper.saveMember(member);
                        }
                        return null;
                    }
                }.execute();
            }

            @Override
            public void onError(String error) {
                // Handle error - offline data will be used
            }
        });
    }

    public DatabaseHelper getDatabaseHelper() {
        return dbHelper;
    }
}
