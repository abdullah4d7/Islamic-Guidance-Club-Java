package com.example.igc.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.igc.R;
import com.example.igc.services.NaatService;
import com.example.igc.services.SyncService;
import com.example.igc.utils.SessionManager;

public class HomeFragment extends Fragment {
    private TextView tvWelcome;
    private Button btnPlayNaat, btnSyncData;
    private SessionManager sessionManager;
    private SyncService syncService;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        sessionManager = new SessionManager(requireContext());
        syncService = new SyncService(requireContext());
        initViews(view);
        setupWelcomeMessage();
        setupButtons();

        return view;
    }

    private void initViews(View view) {
        tvWelcome = view.findViewById(R.id.tvWelcome);
        btnPlayNaat = view.findViewById(R.id.btnPlayNaat);
        btnSyncData = view.findViewById(R.id.btnSyncData);
    }

    private void setupWelcomeMessage() {
        String userName = sessionManager.getUserName();
        if (userName != null) {
            tvWelcome.setText("Welcome, " + userName + "!");
        }
    }

    private void setupButtons() {
        btnSyncData.setOnClickListener(v -> {
            syncService.syncAllData();
        });

        btnPlayNaat.setOnClickListener(v -> {
            // Start Naat service with sample URL - replace with actual Naat URL
            Intent intent = new Intent(requireContext(), NaatService.class);
            intent.putExtra("naat_url", "https://example.com/naat.mp3"); // Replace with actual URL
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                requireContext().startForegroundService(intent);
            } else {
                requireContext().startService(intent);
            }
        });
    }
}
