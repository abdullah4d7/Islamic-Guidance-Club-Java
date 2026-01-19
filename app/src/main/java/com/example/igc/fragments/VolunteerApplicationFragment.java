package com.example.igc.fragments;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.RadioGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;

import com.example.igc.R;
import com.example.igc.models.Application;
import com.example.igc.services.FirebaseDatabaseService;
import com.example.igc.utils.Constants;
import com.example.igc.utils.SessionManager;
import com.example.igc.utils.Validators;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class VolunteerApplicationFragment extends Fragment {
    private EditText etPosition, etMessage;
    private RadioGroup rgApplicationType;
    private Button btnSubmit;
    private FirebaseDatabaseService databaseService;
    private SessionManager sessionManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_volunteer_application, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        sessionManager = new SessionManager(requireContext());
        initViews(view);
        setupSubmit();

        return view;
    }

    private void initViews(View view) {
        etPosition = view.findViewById(R.id.etPosition);
        etMessage = view.findViewById(R.id.etMessage);
        rgApplicationType = view.findViewById(R.id.rgApplicationType);
        btnSubmit = view.findViewById(R.id.btnSubmit);
    }

    private void setupSubmit() {
        btnSubmit.setOnClickListener(v -> {
            String position = etPosition.getText().toString().trim();
            String message = etMessage.getText().toString().trim();

            if (!Validators.isNotEmpty(position) || !Validators.isNotEmpty(message)) {
                Toast.makeText(requireContext(), "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            String applicationType = rgApplicationType.getCheckedRadioButtonId() == R.id.rbVolunteer
                    ? "volunteer" : etPosition.getText().toString().trim();

            String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
            Application application = new Application(
                    null,
                    sessionManager.getUserId(),
                    sessionManager.getUserName(),
                    sessionManager.getUserEmail(),
                    applicationType,
                    message,
                    timestamp,
                    Constants.STATUS_PENDING
            );

            databaseService.submitApplication(application, new FirebaseDatabaseService.DatabaseCallback() {
                @Override
                public void onSuccess() {
                    Toast.makeText(requireContext(), R.string.application_submitted, Toast.LENGTH_SHORT).show();
                    etPosition.setText("");
                    etMessage.setText("");
                }

                @Override
                public void onError(String error) {
                    Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                }
            });
        });
    }
}
