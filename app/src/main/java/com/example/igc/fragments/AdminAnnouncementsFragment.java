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
import com.example.igc.adapters.AnnouncementAdapter;
import com.example.igc.models.Announcement;
import com.example.igc.services.FirebaseDatabaseService;
import com.example.igc.utils.Validators;
import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;

public class AdminAnnouncementsFragment extends Fragment {
    private RecyclerView rvAnnouncements;
    private FloatingActionButton fabAddAnnouncement;
    private AnnouncementAdapter adapter;
    private FirebaseDatabaseService databaseService;
    private List<Announcement> announcements;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_admin_announcements, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        initViews(view);
        initRecyclerView();
        loadAnnouncements();

        fabAddAnnouncement.setOnClickListener(v -> showAddOrEditDialog(null));

        return view;
    }

    private void initViews(View view) {
        rvAnnouncements = view.findViewById(R.id.rvAnnouncements);
        fabAddAnnouncement = view.findViewById(R.id.fabAddAnnouncement);
    }

    private void initRecyclerView() {
        announcements = new ArrayList<>();
        adapter = new AnnouncementAdapter(announcements, requireContext());
        adapter.setOnItemClickListener((announcement, position) -> showAddOrEditDialog(announcement));
        adapter.setOnItemLongClickListener((announcement, position) -> showDeleteDialog(announcement));
        rvAnnouncements.setLayoutManager(new LinearLayoutManager(requireContext()));
        rvAnnouncements.setAdapter(adapter);
    }

    private void loadAnnouncements() {
        databaseService.getAnnouncements(new FirebaseDatabaseService.AnnouncementsCallback() {
            @Override
            public void onAnnouncementsLoaded(List<Announcement> announcementList) {
                announcements.clear();
                announcements.addAll(announcementList);
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onError(String error) {
                Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void showAddOrEditDialog(@Nullable Announcement announcement) {
        AlertDialog.Builder builder = new AlertDialog.Builder(requireContext());
        View dialogView = getLayoutInflater().inflate(R.layout.dialog_announcement, null);
        builder.setView(dialogView);

        EditText etTitle = dialogView.findViewById(R.id.etTitle);
        EditText etMessage = dialogView.findViewById(R.id.etMessage);
        EditText etAuthor = dialogView.findViewById(R.id.etAuthor);
        Button btnSave = dialogView.findViewById(R.id.btnSave);

        if (announcement != null) {
            etTitle.setText(announcement.getTitle());
            etMessage.setText(announcement.getMessage());
            etAuthor.setText(announcement.getAuthor());
        }

        AlertDialog dialog = builder.create();
        btnSave.setOnClickListener(v -> {
            String title = etTitle.getText().toString().trim();
            String message = etMessage.getText().toString().trim();
            String author = etAuthor.getText().toString().trim();

            if (!Validators.isNotEmpty(title) || !Validators.isNotEmpty(message)) {
                Toast.makeText(requireContext(), R.string.error_fill_required_fields, Toast.LENGTH_SHORT).show();
                return;
            }

            // Optional: allow empty author; default to "Admin"
            if (!Validators.isNotEmpty(author)) {
                author = "Admin";
            }

            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm", Locale.getDefault()).format(new Date());

            if (announcement == null) {
                Announcement newAnnouncement = new Announcement(null, title, message, timestamp, author);
                databaseService.addAnnouncement(newAnnouncement, new FirebaseDatabaseService.DatabaseCallback() {
                    @Override
                    public void onSuccess() {
                        Toast.makeText(requireContext(), R.string.announcement_added, Toast.LENGTH_SHORT).show();
                        dialog.dismiss();
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                    }
                });
            } else {
                if (!Validators.isNotEmpty(announcement.getAnnouncementId())) {
                    Toast.makeText(requireContext(), "Announcement ID missing. Cannot update.", Toast.LENGTH_SHORT).show();
                    return;
                }
                announcement.setTitle(title);
                announcement.setMessage(message);
                announcement.setAuthor(author);
                announcement.setTimestamp(timestamp);
                databaseService.updateAnnouncement(announcement, new FirebaseDatabaseService.DatabaseCallback() {
                    @Override
                    public void onSuccess() {
                        Toast.makeText(requireContext(), R.string.announcement_updated, Toast.LENGTH_SHORT).show();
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

    private void showDeleteDialog(Announcement announcement) {
        new AlertDialog.Builder(requireContext())
                .setTitle(R.string.delete)
                .setMessage("Are you sure you want to delete this announcement?")
                .setPositiveButton(R.string.delete, (dialog, which) -> {
                    if (!Validators.isNotEmpty(announcement.getAnnouncementId())) {
                        Toast.makeText(requireContext(), "Announcement ID missing. Cannot delete.", Toast.LENGTH_SHORT).show();
                        return;
                    }
                    databaseService.deleteAnnouncement(announcement.getAnnouncementId(), new FirebaseDatabaseService.DatabaseCallback() {
                        @Override
                        public void onSuccess() {
                            Toast.makeText(requireContext(), R.string.announcement_deleted, Toast.LENGTH_SHORT).show();
                        }

                        @Override
                        public void onError(String error) {
                            Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                        }
                    });
                })
                .setNegativeButton(R.string.cancel, null)
                .show();
    }
}

