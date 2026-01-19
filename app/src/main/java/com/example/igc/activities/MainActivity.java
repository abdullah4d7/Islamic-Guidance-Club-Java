package com.example.igc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;

import com.example.igc.R;
import com.example.igc.fragments.AnnouncementsFragment;
import com.example.igc.fragments.EventsFragment;
import com.example.igc.fragments.FeedbackFragment;
import com.example.igc.fragments.GalleryFragment;
import com.example.igc.fragments.HierarchyFragment;
import com.example.igc.fragments.HomeFragment;
import com.example.igc.fragments.ProfileFragment;
import com.example.igc.fragments.VolunteerApplicationFragment;
import com.example.igc.utils.SessionManager;
import com.google.android.material.bottomnavigation.BottomNavigationView;
import com.google.android.material.navigation.NavigationBarView;

public class MainActivity extends AppCompatActivity {
    private BottomNavigationView bottomNavigationView;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        sessionManager = new SessionManager(this);

        // Redirect admins to AdminActivity
        if (sessionManager.isAdmin()) {
            startActivity(new Intent(this, AdminActivity.class));
            finish();
            return;
        }

        initViews();
        setupBottomNavigation();

        // Load default fragment
        if (savedInstanceState == null) {
            loadFragment(new HomeFragment());
        }
    }

    private void initViews() {
        bottomNavigationView = findViewById(R.id.bottomNavigationView);
    }

    private void setupBottomNavigation() {
        bottomNavigationView.setOnItemSelectedListener(new NavigationBarView.OnItemSelectedListener() {
            @Override
            public boolean onNavigationItemSelected(@NonNull MenuItem item) {
                Fragment fragment = null;
                int itemId = item.getItemId();

                if (itemId == R.id.nav_home) {
                    fragment = new HomeFragment();
                } else if (itemId == R.id.nav_events) {
                    fragment = new EventsFragment();
                } else if (itemId == R.id.nav_gallery) {
                    fragment = new GalleryFragment();
                } else if (itemId == R.id.nav_announcements) {
                    fragment = new AnnouncementsFragment();
                } else if (itemId == R.id.nav_hierarchy) {
                    fragment = new HierarchyFragment();
                } else if (itemId == R.id.nav_feedback) {
                    fragment = new FeedbackFragment();
                } else if (itemId == R.id.nav_volunteer) {
                    fragment = new VolunteerApplicationFragment();
                } else if (itemId == R.id.nav_profile) {
                    fragment = new ProfileFragment();
                }

                if (fragment != null) {
                    loadFragment(fragment);
                    return true;
                }
                return false;
            }
        });
    }

    private void loadFragment(Fragment fragment) {
        getSupportFragmentManager().beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .commit();
    }

    public void logout() {
        sessionManager.logout();
        Intent intent = new Intent(this, LoginActivity.class);
        intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
        startActivity(intent);
        finish();
    }
}
