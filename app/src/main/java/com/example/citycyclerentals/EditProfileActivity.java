package com.example.citycyclerentals;

import android.content.SharedPreferences;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class EditProfileActivity extends AppCompatActivity {

    private EditText etName, etEmail, etPhone, etCreditCard;
    private Button btnSaveChanges;
    private SharedPreferences sharedPreferences;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_edit_profile); // Ensure correct layout

        // Initialize views
        etName = findViewById(R.id.etName);
        etEmail = findViewById(R.id.etEmail);
        etPhone = findViewById(R.id.etPhone);
        etCreditCard = findViewById(R.id.etCreditCard);
        btnSaveChanges = findViewById(R.id.btnSaveChanges);

        // Check if views are properly initialized
        if (btnSaveChanges == null) {
            Log.e("EditProfileActivity", "btnSaveChanges is NULL");
            return;
        }

        // Initialize SharedPreferences
        sharedPreferences = getSharedPreferences("UserProfile", MODE_PRIVATE);

        // Load existing data
        loadProfileData();

        // Set click listener on the button
        btnSaveChanges.setOnClickListener(v -> {
            Log.d("EditProfileActivity", "Save Changes Button Clicked"); // Debugging log
            saveChanges();
        });
    }

    private void loadProfileData() {
        String name = sharedPreferences.getString("name", "");
        String email = sharedPreferences.getString("email", "");
        String phone = sharedPreferences.getString("phone", "");
        String creditCard = sharedPreferences.getString("creditCard", "");

        etName.setText(name);
        etEmail.setText(email);
        etPhone.setText(phone);
        etCreditCard.setText(creditCard);
    }

    private void saveChanges() {
        String name = etName.getText().toString().trim();
        String email = etEmail.getText().toString().trim();
        String phone = etPhone.getText().toString().trim();
        String creditCard = etCreditCard.getText().toString().trim();

        // Basic validation
        if (name.isEmpty()) {
            etName.setError("Enter your full name");
            return;
        }
        if (email.isEmpty()) {
            etEmail.setError("Enter your email");
            return;
        }
        if (phone.isEmpty()) {
            etPhone.setError("Enter your phone number");
            return;
        }
        if (creditCard.isEmpty()) {
            etCreditCard.setError("Enter your credit card number");
            return;
        }

        // Save to SharedPreferences
        SharedPreferences.Editor editor = sharedPreferences.edit();
        editor.putString("name", name);
        editor.putString("email", email);
        editor.putString("phone", phone);
        editor.putString("creditCard", creditCard);
        editor.apply(); // Save data

        Log.d("EditProfileActivity", "Profile Updated Successfully"); // Debugging log

        // Ensure Toast runs on the main thread
        runOnUiThread(() -> {
            Toast.makeText(EditProfileActivity.this, "Profile updated successfully!", Toast.LENGTH_LONG).show();
        });
    }
}
