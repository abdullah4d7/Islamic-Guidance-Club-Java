package com.example.igc.fragments;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.igc.R;
import com.example.igc.adapters.MemberAdapter;
import com.example.igc.models.Member;
import com.example.igc.services.FirebaseDatabaseService;
import com.example.igc.utils.Validators;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class AdminHierarchyFragment extends Fragment {
    private RecyclerView rvMembers;
    private FloatingActionButton fabAddMember;
    private MemberAdapter adapter;
    private FirebaseDatabaseService databaseService;
    private List<Member> members;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_hierarchy, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        initViews(view);
        initRecyclerView();
        loadMembers();

        fabAddMember.setOnClickListener(v -> showAddMemberDialog(null));

        return view;
    }

    private void initViews(View view) {
        rvMembers = view.findViewById(R.id.rvMembers);
        fabAddMember = view.findViewById(R.id.fabAddMember);
    }

    private void initRecyclerView() {
        members = new ArrayList<>();
        adapter = new MemberAdapter(members, requireContext());
        adapter.setOnItemClickListener((member, position) -> showEditMemberDialog(member, position));
        adapter.setOnItemLongClickListener((member, position) -> {
            showDeleteDialog(member);

        });
        rvMembers.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvMembers.setAdapter(adapter);
    }

    private void loadMembers() {
        databaseService.getHierarchy(new FirebaseDatabaseService.HierarchyCallback() {
            @Override
            public void onHierarchyLoaded(List<Member> memberList) {
                members.clear();
                members.addAll(memberList);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showAddMemberDialog(Member member) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_member, null);
        builder.setView(dialogView);

        EditText etName = dialogView.findViewById(R.id.etName);
        EditText etRole = dialogView.findViewById(R.id.etRole);
        EditText etContact = dialogView.findViewById(R.id.etContact);
        EditText etDescription = dialogView.findViewById(R.id.etDescription);
        EditText etImageUrl = dialogView.findViewById(R.id.etImageUrl);
        Button btnSave = dialogView.findViewById(R.id.btnSave);

        if (member != null) {
            etName.setText(member.getName());
            etRole.setText(member.getRole());
            etContact.setText(member.getContact());
            etDescription.setText(member.getDescription());
            etImageUrl.setText(member.getImageUrl());
        }

        AlertDialog dialog = builder.create();
        btnSave.setOnClickListener(v -> {
            String name = etName.getText().toString().trim();
            String role = etRole.getText().toString().trim();
            String contact = etContact.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String imageUrl = etImageUrl.getText().toString().trim();

            if (!Validators.isNotEmpty(name) || !Validators.isNotEmpty(role)) {
                Toast.makeText(requireContext(), "Please fill name and role", Toast.LENGTH_SHORT).show();
                return;
            }

            if (member == null) {
                Member newMember = new Member(null, name, role, contact, description, imageUrl);
                databaseService.addMember(newMember, new FirebaseDatabaseService.DatabaseCallback() {
                    @Override
                    public void onSuccess() {
                        Toast.makeText(requireContext(), "Member added successfully", Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                member.setName(name);
                member.setRole(role);
                member.setContact(contact);
                member.setDescription(description);
                member.setImageUrl(imageUrl);
                databaseService.updateMember(member, new FirebaseDatabaseService.DatabaseCallback() {
                    @Override
                    public void onSuccess() {
                        Toast.makeText(requireContext(), "Member updated successfully", Toast.LENGTH_SHORT).show();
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

    private void showEditMemberDialog(Member member, int position) {
        showAddMemberDialog(member);
    }

    private void showDeleteDialog(Member member) {
        new AlertDialog.Builder(requireContext())
                .setTitle("Delete Member")
                .setMessage("Are you sure you want to delete this member?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    databaseService.deleteMember(member.getMemberId(), new FirebaseDatabaseService.DatabaseCallback() {
                        @Override
                        public void onSuccess() {
                            Toast.makeText(requireContext(), "Member deleted", Toast.LENGTH_SHORT).show();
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
