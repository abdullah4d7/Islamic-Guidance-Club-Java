package com.example.igc.activities;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.example.igc.R;
import com.example.igc.services.FirebaseAuthService;
import com.example.igc.services.FirebaseDatabaseService;
import com.example.igc.utils.Constants;
import com.example.igc.utils.SessionManager;
import com.example.igc.utils.Validators;
import com.example.igc.models.User;

public class LoginActivity extends AppCompatActivity {
    private EditText etEmail, etPassword;
    private Button btnLogin;
    private TextView tvRegister;
    private FirebaseAuthService authService;
    private FirebaseDatabaseService databaseService;
    private SessionManager sessionManager;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_login);

        initViews();
        initServices();

        btnLogin.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                handleLogin();
            }
        });

        tvRegister.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(LoginActivity.this, RegisterActivity.class));
            }
        });
    }

    private void initViews() {
        etEmail = findViewById(R.id.etEmail);
        etPassword = findViewById(R.id.etPassword);
        btnLogin = findViewById(R.id.btnLogin);
        tvRegister = findViewById(R.id.tvRegister);
    }

    private void initServices() {
        authService = new FirebaseAuthService(this);
        databaseService = new FirebaseDatabaseService(this);
        sessionManager = new SessionManager(this);
    }

    private void handleLogin() {
        String email = etEmail.getText().toString().trim();
        String password = etPassword.getText().toString().trim();

        // Validation
        if (!Validators.isNotEmpty(email) || !Validators.isNotEmpty(password)) {
            Toast.makeText(this, R.string.error_empty_fields, Toast.LENGTH_SHORT).show();
            return;
        }

        if (!Validators.isValidUCPEmail(email)) {
            Toast.makeText(this, R.string.error_invalid_email, Toast.LENGTH_SHORT).show();
            return;
        }

        // Normalise email to match pattern requirements
        email = email.toLowerCase();

        btnLogin.setEnabled(false);
        btnLogin.setText(R.string.loading);

        authService.loginUser(email, password, new FirebaseAuthService.AuthCallback() {
            @Override
            public void onSuccess(String userId) {
                // Get user data and save to session
                databaseService.getUserData(userId, new FirebaseDatabaseService.UserDataCallback() {
                    @Override
                    public void onUserLoaded(User user) {
                        if (user != null) {
                            sessionManager.createLoginSession(
                                    user.getUserId(),
                                    user.getName(),
                                    user.getEmail(),
                                    user.getRole()
                            );
                            Toast.makeText(LoginActivity.this, R.string.login_success, Toast.LENGTH_SHORT).show();
                            startActivity(new Intent(LoginActivity.this, MainActivity.class));
                            finish();
                        } else {
                            Toast.makeText(LoginActivity.this, R.string.error_wrong_credentials, Toast.LENGTH_SHORT).show();
                            btnLogin.setEnabled(true);
                            btnLogin.setText(R.string.login);
                        }
                    }

                    @Override
                    public void onError(String error) {
                        Toast.makeText(LoginActivity.this, error, Toast.LENGTH_SHORT).show();
                        btnLogin.setEnabled(true);
                        btnLogin.setText(R.string.login);
                    }
                });
            }

            @Override
            public void onFailure(String error) {
                Toast.makeText(LoginActivity.this,
                        error != null ? error : getString(R.string.error_wrong_credentials),
                        Toast.LENGTH_SHORT).show();
                btnLogin.setEnabled(true);
                btnLogin.setText(R.string.login);
            }
        });
    }
}
