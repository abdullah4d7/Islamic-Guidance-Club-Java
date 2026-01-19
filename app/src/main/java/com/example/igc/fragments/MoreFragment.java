package com.example.igc.fragments;

import android.content.Intent;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.igc.R;
import com.example.igc.services.NaatService;

public class MoreFragment extends Fragment {

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_more, container, false);

        Button btnGallery = view.findViewById(R.id.btnGallery);
        Button btnHierarchy = view.findViewById(R.id.btnHierarchy);
        Button btnFeedback = view.findViewById(R.id.btnFeedback);
        Button btnApply = view.findViewById(R.id.btnApply);
        Button btnPlayNaat = view.findViewById(R.id.btnPlayNaat);

        btnGallery.setOnClickListener(v -> openFragment(new GalleryFragment()));
        btnHierarchy.setOnClickListener(v -> openFragment(new HierarchyFragment()));
        btnFeedback.setOnClickListener(v -> openFragment(new FeedbackFragment()));
        btnApply.setOnClickListener(v -> openFragment(new VolunteerApplicationFragment()));

        btnPlayNaat.setOnClickListener(v -> {
            Intent intent = new Intent(requireContext(), NaatService.class);
            intent.putExtra("naat_url", "https://example.com/naat.mp3"); // Replace with real URL
            if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.O) {
                requireContext().startForegroundService(intent);
            } else {
                requireContext().startService(intent);
            }
        });

        return view;
    }

    private void openFragment(Fragment fragment) {
        getParentFragmentManager()
                .beginTransaction()
                .replace(R.id.fragmentContainer, fragment)
                .addToBackStack(null)
                .commit();
    }
}

