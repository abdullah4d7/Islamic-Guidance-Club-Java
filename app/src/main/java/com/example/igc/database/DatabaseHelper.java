package com.example.igc.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

import com.example.igc.models.Announcement;
import com.example.igc.models.Event;
import com.example.igc.models.Member;

import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "IGC.db";
    private static final int DATABASE_VERSION = 1;

    // Events Table
    private static final String TABLE_EVENTS = "events";
    private static final String COL_EVENT_ID = "event_id";
    private static final String COL_EVENT_TITLE = "title";
    private static final String COL_EVENT_DESCRIPTION = "description";
    private static final String COL_EVENT_DATE = "date";
    private static final String COL_EVENT_STATUS = "status";
    private static final String COL_EVENT_IMAGE_URL = "image_url";

    // Announcements Table
    private static final String TABLE_ANNOUNCEMENTS = "announcements";
    private static final String COL_ANN_ID = "announcement_id";
    private static final String COL_ANN_TITLE = "title";
    private static final String COL_ANN_MESSAGE = "message";
    private static final String COL_ANN_TIMESTAMP = "timestamp";
    private static final String COL_ANN_AUTHOR = "author";

    // Hierarchy Table
    private static final String TABLE_HIERARCHY = "hierarchy";
    private static final String COL_MEMBER_ID = "member_id";
    private static final String COL_MEMBER_NAME = "name";
    private static final String COL_MEMBER_ROLE = "role";
    private static final String COL_MEMBER_CONTACT = "contact";
    private static final String COL_MEMBER_DESCRIPTION = "description";
    private static final String COL_MEMBER_IMAGE_URL = "image_url";

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        // Create Events table
        String createEventsTable = "CREATE TABLE " + TABLE_EVENTS + " (" +
                COL_EVENT_ID + " TEXT PRIMARY KEY, " +
                COL_EVENT_TITLE + " TEXT, " +
                COL_EVENT_DESCRIPTION + " TEXT, " +
                COL_EVENT_DATE + " TEXT, " +
                COL_EVENT_STATUS + " TEXT, " +
                COL_EVENT_IMAGE_URL + " TEXT)";
        db.execSQL(createEventsTable);

        // Create Announcements table
        String createAnnouncementsTable = "CREATE TABLE " + TABLE_ANNOUNCEMENTS + " (" +
                COL_ANN_ID + " TEXT PRIMARY KEY, " +
                COL_ANN_TITLE + " TEXT, " +
                COL_ANN_MESSAGE + " TEXT, " +
                COL_ANN_TIMESTAMP + " TEXT, " +
                COL_ANN_AUTHOR + " TEXT)";
        db.execSQL(createAnnouncementsTable);

        // Create Hierarchy table
        String createHierarchyTable = "CREATE TABLE " + TABLE_HIERARCHY + " (" +
                COL_MEMBER_ID + " TEXT PRIMARY KEY, " +
                COL_MEMBER_NAME + " TEXT, " +
                COL_MEMBER_ROLE + " TEXT, " +
                COL_MEMBER_CONTACT + " TEXT, " +
                COL_MEMBER_DESCRIPTION + " TEXT, " +
                COL_MEMBER_IMAGE_URL + " TEXT)";
        db.execSQL(createHierarchyTable);
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_EVENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_ANNOUNCEMENTS);
        db.execSQL("DROP TABLE IF EXISTS " + TABLE_HIERARCHY);
        onCreate(db);
    }

    // Events Operations
    public void saveEvent(Event event) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_EVENT_ID, event.getEventId());
        values.put(COL_EVENT_TITLE, event.getTitle());
        values.put(COL_EVENT_DESCRIPTION, event.getDescription());
        values.put(COL_EVENT_DATE, event.getDate());
        values.put(COL_EVENT_STATUS, event.getStatus());
        values.put(COL_EVENT_IMAGE_URL, event.getImageUrl());
        db.replace(TABLE_EVENTS, null, values);
        db.close();
    }

    public List<Event> getAllEvents() {
        List<Event> events = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_EVENTS, null);

        if (cursor.moveToFirst()) {
            do {
                Event event = new Event();
                event.setEventId(cursor.getString(cursor.getColumnIndexOrThrow(COL_EVENT_ID)));
                event.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COL_EVENT_TITLE)));
                event.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COL_EVENT_DESCRIPTION)));
                event.setDate(cursor.getString(cursor.getColumnIndexOrThrow(COL_EVENT_DATE)));
                event.setStatus(cursor.getString(cursor.getColumnIndexOrThrow(COL_EVENT_STATUS)));
                event.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow(COL_EVENT_IMAGE_URL)));
                events.add(event);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return events;
    }

    public void deleteEvent(String eventId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_EVENTS, COL_EVENT_ID + "=?", new String[]{eventId});
        db.close();
    }

    // Announcements Operations
    public void saveAnnouncement(Announcement announcement) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_ANN_ID, announcement.getAnnouncementId());
        values.put(COL_ANN_TITLE, announcement.getTitle());
        values.put(COL_ANN_MESSAGE, announcement.getMessage());
        values.put(COL_ANN_TIMESTAMP, announcement.getTimestamp());
        values.put(COL_ANN_AUTHOR, announcement.getAuthor());
        db.replace(TABLE_ANNOUNCEMENTS, null, values);
        db.close();
    }

    public List<Announcement> getAllAnnouncements() {
        List<Announcement> announcements = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_ANNOUNCEMENTS + " ORDER BY " + COL_ANN_TIMESTAMP + " DESC", null);

        if (cursor.moveToFirst()) {
            do {
                Announcement announcement = new Announcement();
                announcement.setAnnouncementId(cursor.getString(cursor.getColumnIndexOrThrow(COL_ANN_ID)));
                announcement.setTitle(cursor.getString(cursor.getColumnIndexOrThrow(COL_ANN_TITLE)));
                announcement.setMessage(cursor.getString(cursor.getColumnIndexOrThrow(COL_ANN_MESSAGE)));
                announcement.setTimestamp(cursor.getString(cursor.getColumnIndexOrThrow(COL_ANN_TIMESTAMP)));
                announcement.setAuthor(cursor.getString(cursor.getColumnIndexOrThrow(COL_ANN_AUTHOR)));
                announcements.add(announcement);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return announcements;
    }

    // Hierarchy Operations
    public void saveMember(Member member) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COL_MEMBER_ID, member.getMemberId());
        values.put(COL_MEMBER_NAME, member.getName());
        values.put(COL_MEMBER_ROLE, member.getRole());
        values.put(COL_MEMBER_CONTACT, member.getContact());
        values.put(COL_MEMBER_DESCRIPTION, member.getDescription());
        values.put(COL_MEMBER_IMAGE_URL, member.getImageUrl());
        db.replace(TABLE_HIERARCHY, null, values);
        db.close();
    }

    public List<Member> getAllMembers() {
        List<Member> members = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM " + TABLE_HIERARCHY, null);

        if (cursor.moveToFirst()) {
            do {
                Member member = new Member();
                member.setMemberId(cursor.getString(cursor.getColumnIndexOrThrow(COL_MEMBER_ID)));
                member.setName(cursor.getString(cursor.getColumnIndexOrThrow(COL_MEMBER_NAME)));
                member.setRole(cursor.getString(cursor.getColumnIndexOrThrow(COL_MEMBER_ROLE)));
                member.setContact(cursor.getString(cursor.getColumnIndexOrThrow(COL_MEMBER_CONTACT)));
                member.setDescription(cursor.getString(cursor.getColumnIndexOrThrow(COL_MEMBER_DESCRIPTION)));
                member.setImageUrl(cursor.getString(cursor.getColumnIndexOrThrow(COL_MEMBER_IMAGE_URL)));
                members.add(member);
            } while (cursor.moveToNext());
        }
        cursor.close();
        db.close();
        return members;
    }

    public void deleteMember(String memberId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_HIERARCHY, COL_MEMBER_ID + "=?", new String[]{memberId});
        db.close();
    }

    // Clear all tables
    public void clearAllData() {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_EVENTS, null, null);
        db.delete(TABLE_ANNOUNCEMENTS, null, null);
        db.delete(TABLE_HIERARCHY, null, null);
        db.close();
    }
}
