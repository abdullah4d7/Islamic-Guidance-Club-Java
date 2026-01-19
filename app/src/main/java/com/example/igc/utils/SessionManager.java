package com.example.igc.utils;

import android.content.Context;
import android.content.SharedPreferences;

public class SessionManager {
    private static final String PREF_NAME = Constants.PREF_NAME;
    private SharedPreferences pref;
    private SharedPreferences.Editor editor;
    private Context context;

    public SessionManager(Context context) {
        this.context = context;
        pref = context.getSharedPreferences(PREF_NAME, Context.MODE_PRIVATE);
        editor = pref.edit();
    }

    public void createLoginSession(String userId, String name, String email, String role) {
        editor.putBoolean(Constants.PREF_IS_LOGGED_IN, true);
        editor.putString(Constants.PREF_USER_ID, userId);
        editor.putString(Constants.PREF_USER_NAME, name);
        editor.putString(Constants.PREF_USER_EMAIL, email);
        editor.putString(Constants.PREF_USER_ROLE, role);
        editor.commit();
    }

    public boolean isLoggedIn() {
        return pref.getBoolean(Constants.PREF_IS_LOGGED_IN, false);
    }

    public String getUserId() {
        return pref.getString(Constants.PREF_USER_ID, null);
    }

    public String getUserName() {
        return pref.getString(Constants.PREF_USER_NAME, null);
    }

    public String getUserEmail() {
        return pref.getString(Constants.PREF_USER_EMAIL, null);
    }

    public String getUserRole() {
        return pref.getString(Constants.PREF_USER_ROLE, Constants.ROLE_USER);
    }

    public boolean isAdmin() {
        return Constants.ROLE_ADMIN.equals(getUserRole());
    }

    public void logout() {
        editor.clear();
        editor.commit();
    }
}
