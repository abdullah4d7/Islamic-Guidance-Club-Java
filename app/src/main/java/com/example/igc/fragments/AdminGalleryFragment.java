package com.example.igc.fragments;

import android.annotation.SuppressLint;
import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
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
import com.example.igc.utils.Constants;
import com.example.igc.utils.Validators;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AdminGalleryFragment extends Fragment {

    private RecyclerView rvGallery;
    private FloatingActionButton fabAddMedia;
    private GalleryAdapter adapter;
    private FirebaseDatabaseService databaseService;
    private List<EventMedia> mediaList;

    private final List<Event> events = new ArrayList<>();

    private AlertDialog currentDialog;
    private Spinner spinnerEvents;
    private EditText etCaption, etImageUrl;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater,
                             @Nullable ViewGroup container,
                             @Nullable Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_admin_gallery, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        initViews(view);
        initRecyclerView();
        loadAllMedia();

        fabAddMedia.setOnClickListener(v -> showAddMediaDialog());

        return view;
    }

    private void initViews(View view) {
        rvGallery = view.findViewById(R.id.rvGallery);
        fabAddMedia = view.findViewById(R.id.fabAddMedia);
    }

    private void initRecyclerView() {
        mediaList = new ArrayList<>();
        adapter = new GalleryAdapter(mediaList, requireContext());
        rvGallery.setLayoutManager(new GridLayoutManager(requireContext(), 2));
        rvGallery.setAdapter(adapter);
    }

    private void loadAllMedia() {
        mediaList.clear();
        databaseService.getEvents(new FirebaseDatabaseService.EventsCallback() {
            @Override
            public void onEventsLoaded(List<Event> eventList) {
                events.clear();
                events.addAll(eventList);
                for (Event event : eventList) {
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
            }

            @Override
            public void onError(String error) {
                // ignore
            }
        });
    }

    @SuppressLint("MissingInflatedId")
    private void showAddMediaDialog() {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_add_media, null);
        builder.setView(dialogView);

        spinnerEvents = dialogView.findViewById(R.id.spinnerEvents);
        etCaption = dialogView.findViewById(R.id.etCaption);
        etImageUrl = dialogView.findViewById(R.id.etImageUrl);
        Button btnUpload = dialogView.findViewById(R.id.btnUpload);

        setupEventSpinner();

        btnUpload.setOnClickListener(v -> uploadMediaByUrl());

        currentDialog = builder.create();
        currentDialog.show();
    }

    private void setupEventSpinner() {
        List<String> eventTitles = new ArrayList<>();
        if (events.isEmpty()) {
            eventTitles.add(getString(R.string.no_events_available));
        } else {
            for (Event event : events) {
                eventTitles.add(event.getTitle() + " (" + event.getDate() + ")");
            }
        }

        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                requireContext(),
                android.R.layout.simple_spinner_item,
                eventTitles
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerEvents.setAdapter(adapter);
    }

    private void uploadMediaByUrl() {

        if (events.isEmpty()) {
            Toast.makeText(requireContext(), R.string.no_events_available, Toast.LENGTH_SHORT).show();
            return;
        }

        int selectedIndex = spinnerEvents.getSelectedItemPosition();
        if (selectedIndex < 0 || selectedIndex >= events.size()) {
            Toast.makeText(requireContext(), R.string.select_event, Toast.LENGTH_SHORT).show();
            return;
        }

        Event selectedEvent = events.get(selectedIndex);

        String imageUrl = etImageUrl.getText().toString().trim();
        if (!Validators.isNotEmpty(imageUrl)) {
            Toast.makeText(requireContext(), "Please enter image URL", Toast.LENGTH_SHORT).show();
            return;
        }

        String caption = etCaption.getText().toString().trim();
        if (!Validators.isNotEmpty(caption)) {
            caption = selectedEvent.getTitle() + " - " + selectedEvent.getDate();
        }

        String timestamp = new SimpleDateFormat(
                "yyyy-MM-dd HH:mm",
                Locale.getDefault()
        ).format(new Date());

        EventMedia media = new EventMedia(
                null,
                selectedEvent.getEventId(),
                imageUrl,
                Constants.MEDIA_IMAGE,
                caption,
                timestamp
        );

        databaseService.addEventMedia(media, new FirebaseDatabaseService.DatabaseCallback() {
            @Override
            public void onSuccess() {
                Toast.makeText(requireContext(), R.string.media_added, Toast.LENGTH_SHORT).show();
                if (currentDialog != null) currentDialog.dismiss();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
