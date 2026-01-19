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
import com.example.igc.adapters.EventAdapter;
import com.example.igc.models.Event;
import com.example.igc.services.FirebaseDatabaseService;
import com.example.igc.utils.Constants;

import java.util.ArrayList;
import java.util.List;

public class EventsFragment extends Fragment {
    private RecyclerView rvUpcomingEvents, rvPastEvents;
    private TextView tvNoUpcomingEvents, tvNoPastEvents;
    private EventAdapter upcomingAdapter, pastAdapter;
    private FirebaseDatabaseService databaseService;
    private List<Event> upcomingEvents, pastEvents;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_events, container, false);

        initViews(view);
        initRecyclerViews();
        loadEvents();

        return view;
    }

    private void initViews(View view) {
        rvUpcomingEvents = view.findViewById(R.id.rvUpcomingEvents);
        rvPastEvents = view.findViewById(R.id.rvPastEvents);
        tvNoUpcomingEvents = view.findViewById(R.id.tvNoUpcomingEvents);
        tvNoPastEvents = view.findViewById(R.id.tvNoPastEvents);
        databaseService = new FirebaseDatabaseService(requireContext());
    }

    private void initRecyclerViews() {
        upcomingEvents = new ArrayList<>();
        pastEvents = new ArrayList<>();

        upcomingAdapter = new EventAdapter(upcomingEvents, requireContext());
        pastAdapter = new EventAdapter(pastEvents, requireContext());

        rvUpcomingEvents.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvUpcomingEvents.setAdapter(upcomingAdapter);

        rvPastEvents.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvPastEvents.setAdapter(pastAdapter);
    }

    private void loadEvents() {
        databaseService.getEvents(new FirebaseDatabaseService.EventsCallback() {
            @Override
            public void onEventsLoaded(List<Event> events) {
                upcomingEvents.clear();
                pastEvents.clear();

                for (Event event : events) {
                    if (Constants.STATUS_UPCOMING.equals(event.getStatus())) {
                        upcomingEvents.add(event);
                    } else if (Constants.STATUS_PAST.equals(event.getStatus())) {
                        pastEvents.add(event);
                    }
                }

                upcomingAdapter.notifyDataSetChanged();
                pastAdapter.notifyDataSetChanged();

                // Show/hide empty state messages
                tvNoUpcomingEvents.setVisibility(upcomingEvents.isEmpty() ? View.VISIBLE : View.GONE);
                tvNoPastEvents.setVisibility(pastEvents.isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onError(String error) {
                // Handle error
            }
        });
    }
}
