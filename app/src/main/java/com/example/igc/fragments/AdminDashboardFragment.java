package com.example.igc.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.igc.R;

public class AdminDashboardFragment extends Fragment {
    private Button btnManageEvents, btnManageHierarchy, btnManageAnnouncements, btnManageGallery, btnViewFeedback, btnManageApplications;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_dashboard, container, false);

        initViews(view);
        setupClickListeners();

        return view;
    }

    private void initViews(View view) {
        btnManageEvents = view.findViewById(R.id.btnManageEvents);
        btnManageHierarchy = view.findViewById(R.id.btnManageHierarchy);
        btnManageAnnouncements = view.findViewById(R.id.btnManageAnnouncements);
        btnManageGallery = view.findViewById(R.id.btnManageGallery);
        btnViewFeedback = view.findViewById(R.id.btnViewFeedback);
        btnManageApplications = view.findViewById(R.id.btnManageApplications);
    }

    private void setupClickListeners() {
        btnManageEvents.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new AdminEventsFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        btnManageHierarchy.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new AdminHierarchyFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        btnManageAnnouncements.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new AdminAnnouncementsFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        btnManageGallery.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new AdminGalleryFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        btnViewFeedback.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new AdminFeedbackFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });

        btnManageApplications.setOnClickListener(v -> {
            if (getActivity() != null) {
                getActivity().getSupportFragmentManager().beginTransaction()
                        .replace(R.id.fragmentContainer, new AdminApplicationsFragment())
                        .addToBackStack(null)
                        .commit();
            }
        });
    }
}
