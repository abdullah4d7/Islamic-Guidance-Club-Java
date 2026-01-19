package com.example.igc.fragments;

import android.app.AlertDialog;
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
import com.example.igc.adapters.ApplicationAdapter;
import com.example.igc.models.Application;
import com.example.igc.services.FirebaseDatabaseService;
import com.example.igc.utils.Constants;

import java.util.ArrayList;
import java.util.List;

public class AdminApplicationsFragment extends Fragment {
    private RecyclerView rvApplications;
    private TextView tvNoApplications;
    private ApplicationAdapter adapter;
    private FirebaseDatabaseService databaseService;
    private List<Application> applications;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_applications, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        initViews(view);
        initRecyclerView();
        loadApplications();

        return view;
    }

    private void initViews(View view) {
        rvApplications = view.findViewById(R.id.rvApplications);
        tvNoApplications = view.findViewById(R.id.tvNoApplications);
    }

    private void initRecyclerView() {
        applications = new ArrayList<>();
        adapter = new ApplicationAdapter(applications, requireContext());
        adapter.setOnApproveListener((application, position) -> {
            databaseService.updateApplicationStatus(application.getApplicationId(),
                    Constants.STATUS_APPROVED, new FirebaseDatabaseService.DatabaseCallback() {
                        @Override
                        public void onSuccess() {
                            Toast.makeText(requireContext(), "Application approved", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onError(String error) {
                            Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                        }
                    });
        });
        adapter.setOnRejectListener((application, position) -> {
            databaseService.updateApplicationStatus(application.getApplicationId(),
                    Constants.STATUS_REJECTED, new FirebaseDatabaseService.DatabaseCallback() {
                        @Override
                        public void onSuccess() {
                            Toast.makeText(requireContext(), "Application rejected", Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onError(String error) {
                            Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                        }
                    });
        });
        rvApplications.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvApplications.setAdapter(adapter);
    }

    private void loadApplications() {
        databaseService.getApplications(new FirebaseDatabaseService.ApplicationsCallback() {
            @Override
            public void onApplicationsLoaded(List<Application> applicationList) {
                applications.clear();
                applications.addAll(applicationList);
                adapter.notifyDataSetChanged();
                tvNoApplications.setVisibility(applications.isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onError(String error) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }
}
