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
import com.example.igc.adapters.MemberAdapter;
import com.example.igc.models.Member;
import com.example.igc.services.FirebaseDatabaseService;

import java.util.ArrayList;
import java.util.List;

/**
 * Displays the society hierarchy using data from Firebase Realtime Database.
 */
public class HierarchyFragment extends Fragment {
    private RecyclerView rvMembers;
    private TextView tvEmptyState;
    private MemberAdapter adapter;
    private FirebaseDatabaseService databaseService;
    private final List<Member> members = new ArrayList<>();

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_hierarchy, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        initViews(view);
        initRecycler();
        loadHierarchy();

        return view;
    }

    private void initViews(View view) {
        rvMembers = view.findViewById(R.id.rvMembers);
        tvEmptyState = view.findViewById(R.id.tvEmptyHierarchy);
    }

    private void initRecycler() {
        adapter = new MemberAdapter(members, requireContext());
        rvMembers.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvMembers.setAdapter(adapter);
    }

    private void loadHierarchy() {
        databaseService.getHierarchy(new FirebaseDatabaseService.HierarchyCallback() {
            @Override
            public void onHierarchyLoaded(List<Member> loadedMembers) {
                members.clear();
                members.addAll(loadedMembers);
                adapter.notifyDataSetChanged();
                tvEmptyState.setVisibility(members.isEmpty() ? View.VISIBLE : View.GONE);
            }

            @Override
            public void onError(String error) {
                tvEmptyState.setText(error);
                tvEmptyState.setVisibility(View.VISIBLE);
            }
        });
    }
}
