package com.example.igc;

import android.app.Application;

import com.google.firebase.FirebaseApp;

public class IGCApplication extends Application {
    @Override
    public void onCreate() {
        super.onCreate();
        // Initialize Firebase
        FirebaseApp.initializeApp(this);
    }
}
