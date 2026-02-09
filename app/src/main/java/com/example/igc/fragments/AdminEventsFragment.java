package com.example.igc.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.igc.R;
import com.example.igc.adapters.EventAdapter;
import com.example.igc.models.Event;
import com.example.igc.services.FirebaseDatabaseService;
import com.example.igc.utils.Constants;
import com.example.igc.utils.Validators;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class AdminEventsFragment extends Fragment {
    private RecyclerView rvEvents;
    private FloatingActionButton fabAddEvent;
    private EventAdapter adapter;
    private FirebaseDatabaseService databaseService;
    private List<Event> events;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_events, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        initViews(view);
        initRecyclerView();
        loadEvents();

        fabAddEvent.setOnClickListener(v -> showAddEventDialog(null));

        return view;
    }

    private void initViews(View view) {
        rvEvents = view.findViewById(R.id.rvEvents);
        fabAddEvent = view.findViewById(R.id.fabAddEvent);
    }

    private void initRecyclerView() {
        events = new ArrayList<>();
        adapter = new EventAdapter(events, requireContext());
        adapter.setOnItemClickListener((event, position) -> showEditEventDialog(event, position));
        adapter.setOnItemLongClickListener((event, position) -> {
            showDeleteDialog(event);

        });
        rvEvents.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvEvents.setAdapter(adapter);
    }

    private void loadEvents() {
        databaseService.getEvents(new FirebaseDatabaseService.EventsCallback() {
            @Override
            public void onEventsLoaded(List<Event> eventList) {
                events.clear();
                events.addAll(eventList);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showAddEventDialog(Event event) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_event, null);
        builder.setView(dialogView);

        EditText etTitle = dialogView.findViewById(R.id.etTitle);
        EditText etDescription = dialogView.findViewById(R.id.etDescription);
        EditText etDate = dialogView.findViewById(R.id.etDate);
        EditText etImageUrl = dialogView.findViewById(R.id.etImageUrl);
        Spinner spinnerStatus = dialogView.findViewById(R.id.spinnerStatus);
        Button btnSave = dialogView.findViewById(R.id.btnSave);

        // Populate status spinner (prevents getSelectedItem() from being null)
        ArrayAdapter<CharSequence> statusAdapter = ArrayAdapter.createFromResource(
                requireContext(),
                R.array.event_status_options,
                android.R.layout.simple_spinner_item
        );
        statusAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerStatus.setAdapter(statusAdapter);

        if (event != null) {
            etTitle.setText(event.getTitle());
            etDescription.setText(event.getDescription());
            etDate.setText(event.getDate());
            etImageUrl.setText(event.getImageUrl());

            // Set spinner selection based on existing event status
            String currentStatus = event.getStatus() != null ? event.getStatus().toLowerCase() : Constants.STATUS_UPCOMING;
            int selectionIndex = Constants.STATUS_PAST.equals(currentStatus) ? 1 : 0;
            spinnerStatus.setSelection(selectionIndex);
        }

        AlertDialog dialog = builder.create();
        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String date = etDate.getText().toString().trim();
            String imageUrl = etImageUrl.getText().toString().trim();

            Object selected = spinnerStatus.getSelectedItem();
            String status = selected != null
                    ? selected.toString().toLowerCase()
                    : Constants.STATUS_UPCOMING;

            if (!Validators.isNotEmpty(title) || !Validators.isNotEmpty(description) || !Validators.isNotEmpty(date)) {
                Toast.makeText(requireContext(), "Please fill all required fields", Toast.LENGTH_SHORT).show();
                return;
            }

            if (event == null) {
                Event newEvent = new Event(null, title, description, date, status, imageUrl);
                databaseService.addEvent(newEvent, new FirebaseDatabaseService.DatabaseCallback() {
                    @Override
                    public void onSuccess() {
                        Toast.makeText(requireContext(), "Event added successfully", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                event.setTitle(title);
                event.setDescription(description);
                event.setDate(date);
                event.setImageUrl(imageUrl);
                event.setStatus(status);
                databaseService.updateEvent(event, new FirebaseDatabaseService.DatabaseCallback() {
                    @Override
                    public void onSuccess() {
                        Toast.makeText(requireContext(), "Event updated successfully", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });

        dialog.show();
    }

    private void showEditEventDialog(Event event, int position) {
        showAddEventDialog(event);
    }

    private void showDeleteDialog(Event event) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Event")
                .setMessage("Are you sure you want to delete this event?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    databaseService.deleteEvent(event.getEventId(), new FirebaseDatabaseService.DatabaseCallback() {
                        @Override
                        public void onSuccess() {
                            Toast.makeText(requireContext(), "Event deleted", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onError(String error) {
                            Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
