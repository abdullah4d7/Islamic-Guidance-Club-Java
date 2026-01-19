package com.example.igc.services;

import android.content.Context;
import android.widget.Toast;

import androidx.annotation.NonNull;

import com.example.igc.models.User;
import com.example.igc.utils.Constants;
import com.google.android.gms.tasks.OnCompleteListener;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.AuthResult;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

public class FirebaseAuthService {
    private FirebaseAuth mAuth;
    private DatabaseReference mDatabase;
    private Context context;

    public FirebaseAuthService(Context context) {
        this.context = context;
        mAuth = FirebaseAuth.getInstance();
        mDatabase = FirebaseDatabase.getInstance().getReference();
    }

    public interface AuthCallback {
        void onSuccess(String userId);
        void onFailure(String error);
    }

    public void registerUser(String email, String password, String name, AuthCallback callback) {
        mAuth.createUserWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (!task.isSuccessful()) {
                            String message = task.getException() != null
                                    ? task.getException().getMessage()
                                    : "Registration failed";
                            callback.onFailure(message);
                            return;
                        }

                        FirebaseUser firebaseUser = mAuth.getCurrentUser();
                        if (firebaseUser == null) {
                            callback.onFailure("User could not be created. Please try again.");
                            return;
                        }

                        String userId = firebaseUser.getUid();
                        // Save user data to database and wait for completion before reporting success
                        User user = new User(userId, name, email, Constants.ROLE_USER);
                        mDatabase.child(Constants.DB_USERS)
                                .child(userId)
                                .setValue(user)
                                .addOnCompleteListener(saveTask -> {
                                    if (saveTask.isSuccessful()) {
                                        callback.onSuccess(userId);
                                    } else {
                                        String error = saveTask.getException() != null
                                                ? saveTask.getException().getMessage()
                                                : "Failed to save user profile";
                                        callback.onFailure(error);
                                    }
                                });
                    }
                });
    }

    public void loginUser(String email, String password, AuthCallback callback) {
        mAuth.signInWithEmailAndPassword(email, password)
                .addOnCompleteListener(new OnCompleteListener<AuthResult>() {
                    @Override
                    public void onComplete(@NonNull Task<AuthResult> task) {
                        if (task.isSuccessful()) {
                            FirebaseUser firebaseUser = mAuth.getCurrentUser();
                            if (firebaseUser != null) {
                                callback.onSuccess(firebaseUser.getUid());
                            }
                        } else {
                            String message = task.getException() != null
                                    ? task.getException().getMessage()
                                    : "Login failed";
                            callback.onFailure(message);
                        }
                    }
                });
    }

    public void logout() {
        mAuth.signOut();
    }

    public FirebaseUser getCurrentUser() {
        return mAuth.getCurrentUser();
    }

    public boolean isUserLoggedIn() {
        return mAuth.getCurrentUser() != null;
    }
}
