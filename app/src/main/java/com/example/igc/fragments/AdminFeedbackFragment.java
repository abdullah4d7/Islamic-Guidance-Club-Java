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
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.igc.R;
import com.example.igc.adapters.FeedbackAdapter;
import com.example.igc.models.Feedback;
import com.example.igc.services.FirebaseDatabaseService;

import java.util.ArrayList;
import java.util.List;

public class AdminFeedbackFragment extends Fragment {
    private RecyclerView rvFeedback;
    private TextView tvNoFeedback;
    private FeedbackAdapter adapter;
    private FirebaseDatabaseService databaseService;
    private List<Feedback> feedbackList;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_feedback, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        initViews(view);
        initRecyclerView();
        loadFeedback();

        return view;
    }

    private void initViews(View view) {
        rvFeedback = view.findViewById(R.id.rvFeedback);
        tvNoFeedback = view.findViewById(R.id.tvNoFeedback);
    }

    private void initRecyclerView() {
        feedbackList = new ArrayList<>();
        adapter = new FeedbackAdapter(feedbackList, requireContext());
        rvFeedback.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvFeedback.setAdapter(adapter);
    }

    private void loadFeedback() {
        databaseService.getFeedback(new FirebaseDatabaseService.FeedbackCallback() {
            @Override
            public void onFeedbackLoaded(List<Feedback> feedbacks) {
                feedbackList.clear();
                feedbackList.addAll(feedbacks);
                adapter.notifyDataSetChanged();
                tvNoFeedback.setVisibility(feedbackList.isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
