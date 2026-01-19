package com.example.igc.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.igc.R;
import com.example.igc.adapters.GalleryAdapter;
import com.example.igc.models.Event;
import com.example.igc.models.EventMedia;
import com.example.igc.services.FirebaseDatabaseService;

import java.util.ArrayList;
import java.util.List;

public class GalleryFragment extends Fragment {
    private RecyclerView rvGallery;
    private TextView tvNoMedia;
    private GalleryAdapter adapter;
    private FirebaseDatabaseService databaseService;
    private List<EventMedia> mediaList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_gallery, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        initViews(view);
        initRecyclerView();
        loadAllMedia();

        return view;
    }

    private void initViews(View view) {
        rvGallery = view.findViewById(R.id.rvGallery);
        tvNoMedia = view.findViewById(R.id.tvNoMedia);
    }

    private void initRecyclerView() {
        mediaList = new ArrayList<>();
        adapter = new GalleryAdapter(mediaList, requireContext());
        rvGallery.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        rvGallery.setAdapter(adapter);
    }

    private void loadAllMedia() {
        // Load all events first, then load media for each
        databaseService.getEvents(new FirebaseDatabaseService.EventsCallback() {
            @Override
            public void onEventsLoaded(List<Event> events) {
                mediaList.clear();
                for (Event event : events) {
                    loadEventMedia(event.getEventId());
                }
            }

            @Override
            public void onError(String error) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void loadEventMedia(String eventId) {
        databaseService.getEventMedia(eventId, new FirebaseDatabaseService.EventMediaCallback() {
            @Override
            public void onMediaLoaded(List<EventMedia> media) {
                mediaList.addAll(media);
                adapter.notifyDataSetChanged();
                tvNoMedia.setVisibility(mediaList.isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onError(String error) {
                // Silently fail for individual events
            }
        });
    }
}
