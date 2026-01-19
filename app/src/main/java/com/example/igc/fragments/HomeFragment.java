package com.example.igc.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.igc.R;
import com.example.igc.utils.SessionManager;

public class HomeFragment extends Fragment {
    private TextView tvWelcome;
    private SessionManager sessionManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        sessionManager = new SessionManager(requireContext());
        initViews(view);
        setupWelcomeMessage();

        return view;
    }

    private void initViews(View view) {
        tvWelcome = view.findViewById(R.id.tvWelcome);
    }

    private void setupWelcomeMessage() {
        String userName = sessionManager.getUserName();
        if (userName != null) {
            tvWelcome.setText("Welcome, " + userName + "!");
        }
    }
}
