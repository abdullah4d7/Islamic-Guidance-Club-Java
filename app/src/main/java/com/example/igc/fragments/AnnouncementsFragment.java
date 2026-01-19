package com.example.igc.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.igc.R;
import com.example.igc.adapters.AnnouncementAdapter;
import com.example.igc.models.Announcement;
import com.example.igc.services.FirebaseDatabaseService;

import java.util.ArrayList;
import java.util.List;

public class AnnouncementsFragment extends Fragment {
    private RecyclerView rvAnnouncements;
    private TextView tvNoAnnouncements;
    private AnnouncementAdapter adapter;
    private FirebaseDatabaseService databaseService;
    private List<Announcement> announcements;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_announcements, container, false);

        initViews(view);
        initRecyclerView();
        loadAnnouncements();

        return view;
    }

    private void initViews(View view) {
        rvAnnouncements = view.findViewById(R.id.rvAnnouncements);
        tvNoAnnouncements = view.findViewById(R.id.tvNoAnnouncements);
        databaseService = new FirebaseDatabaseService(requireContext());
    }

    private void initRecyclerView() {
        announcements = new ArrayList<>();
        adapter = new AnnouncementAdapter(announcements, requireContext());
        rvAnnouncements.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvAnnouncements.setAdapter(adapter);
    }

    private void loadAnnouncements() {
        databaseService.getAnnouncements(new FirebaseDatabaseService.AnnouncementsCallback() {
            @Override
            public void onAnnouncementsLoaded(List<Announcement> announcementList) {
                announcements.clear();
                announcements.addAll(announcementList);
                adapter.notifyDataSetChanged();
                tvNoAnnouncements.setVisibility(announcements.isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onError(String error) {
                // Handle error
            }
        });
    }
}
