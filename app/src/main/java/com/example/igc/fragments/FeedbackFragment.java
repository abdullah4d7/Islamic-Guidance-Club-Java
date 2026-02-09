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
import com.example.igc.models.Feedback;
import com.example.igc.services.FirebaseDatabaseService;
import com.example.igc.utils.Constants;
import com.example.igc.utils.SessionManager;
import com.example.igc.utils.Validators;

import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;

public class FeedbackFragment extends Fragment {
    private EditText etFeedback;
    private Button btnSubmit;
    private RadioGroup rgFeedbackType;
    private FirebaseDatabaseService databaseService;
    private SessionManager sessionManager;

    @Nullable
    @Override
    public View onCreateView(@NonNull LayoutInflater inflater, @Nullable ViewGroup container, @Nullable Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_feedback, container, false);

        databaseService = new FirebaseDatabaseService(requireContext());
        sessionManager = new SessionManager(requireContext());
        initViews(view);
        setupSubmit();

        return view;
    }

    private void initViews(View view) {
        etFeedback = view.findViewById(R.id.etFeedback);
        btnSubmit = view.findViewById(R.id.btnSubmit);
        rgFeedbackType = view.findViewById(R.id.rgFeedbackType);
    }

    private void setupSubmit() {
        btnSubmit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String message = etFeedback.getText().toString().trim();

                if (!Validators.isNotEmpty(message)) {
                    Toast.makeText(requireContext(), "Please enter your feedback", Toast.LENGTH_SHORT).show();
                    return;
                }

                String selectedType = rgFeedbackType.getCheckedRadioButtonId() == R.id.rbSuggestion
                        ? Constants.TYPE_SUGGESTION
                        : Constants.TYPE_FEEDBACK;

                String timestamp = new SimpleDateFormat("yyyy-MM-dd HH:mm:ss", Locale.getDefault()).format(new Date());
                Feedback feedback = new Feedback(
                        null,
                        sessionManager.getUserId(),
                        sessionManager.getUserName(),
                        sessionManager.getUserEmail(),
                        message,
                        timestamp,
                        selectedType
                );

                databaseService.submitFeedback(feedback, new FirebaseDatabaseService.DatabaseCallback() {
                    @Override
                    public void onSuccess() {
                        Toast.makeText(requireContext(), R.string.feedback_submitted, Toast.LENGTH_SHORT).show();
                        etFeedback.setText("");
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(requireContext(), error, Toast.LENGTH_SHORT).show();
                    }
                });
            }
        });
    }
}
