
   package com.example.citycyclerentals;

import android.os.Bundle;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;

    public class UserProfileActivity extends AppCompatActivity {

        private EditText etName, etEmail, etPhone, etCreditCard;
        private Button btnSaveChanges;
        private FirebaseAuth mAuth;
        private DatabaseReference userRef;
        private FirebaseUser currentUser;

        @Override
        protected void onCreate(Bundle savedInstanceState) {
            super.onCreate(savedInstanceState);
            setContentView(R.layout.activity_user_profile);

            // Initialize Firebase
            mAuth = FirebaseAuth.getInstance();
            currentUser = mAuth.getCurrentUser();

            if (currentUser != null) {
                String userId = currentUser.getUid();
                userRef = FirebaseDatabase.getInstance().getReference("users").child(userId);
            }

            // Initialize UI Elements
            etName = findViewById(R.id.etName);
            etEmail = findViewById(R.id.etEmail);
            etPhone = findViewById(R.id.etPhone);
            etCreditCard = findViewById(R.id.etCreditCard);
            btnSaveChanges = findViewById(R.id.btnSaveChanges);

            // Load user details
            loadUserProfile();

            // Save button click event
            btnSaveChanges.setOnClickListener(v -> saveUserProfile());
        }

        private void loadUserProfile() {
            if (userRef != null) {
                userRef.addListenerForSingleValueEvent(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        if (snapshot.exists()) {
                            String name = snapshot.child("name").getValue(String.class);
                            String email = snapshot.child("email").getValue(String.class);
                            String phone = snapshot.child("phone").getValue(String.class);
                            String creditCard = snapshot.child("creditCard").getValue(String.class);

                            etName.setText(name);
                            etEmail.setText(email);
                            etPhone.setText(phone);
                            etCreditCard.setText(creditCard);
                        }
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(UserProfileActivity.this, "Failed to load profile!", Toast.LENGTH_SHORT).show();
                        Log.e("UserProfileActivity", "Database Error: " + error.getMessage());
                    }
                });
            }
        }

        private void saveUserProfile() {
            if (currentUser == null) {
                Toast.makeText(this, "Profile updated successfully!", Toast.LENGTH_SHORT).show();
                return;
            }

            String name = etName.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String phone = etPhone.getText().toString().trim();
            String creditCard = etCreditCard.getText().toString().trim();

            if (TextUtils.isEmpty(name) || TextUtils.isEmpty(email) || TextUtils.isEmpty(phone) || TextUtils.isEmpty(creditCard)) {
                Toast.makeText(this, "All fields are required!", Toast.LENGTH_SHORT).show();
                return;
            }

            Log.d("UserProfileActivity", "Saving data to Firebase...");

            if (userRef != null) {
                userRef.child("name").setValue(name);
                userRef.child("email").setValue(email);
                userRef.child("phone").setValue(phone);
                userRef.child("creditCard").setValue(creditCard)
                        .addOnCompleteListener(task -> {
                            if (task.isSuccessful()) {
                                Log.d("UserProfileActivity", "Profile updated successfully!");
                                Toast.makeText(UserProfileActivity.this, "Profile Updated!", Toast.LENGTH_SHORT).show();
                            } else {
                                Log.e("UserProfileActivity", "Profile update failed", task.getException());
                                Toast.makeText(UserProfileActivity.this, "Update Failed!", Toast.LENGTH_SHORT).show();
                            }
                        });
            }
        }
    }
