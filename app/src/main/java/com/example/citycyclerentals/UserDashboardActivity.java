package com.example.citycyclerentals;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;

public class UserDashboardActivity extends AppCompatActivity {

    Button btnEditProfile, btnRentBicycle, btnManagePayment, btnViewRentalInfo, btnTypeofBicycle, btnLogout;
    FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_user_dashboard); // Ensure this layout exists

        mAuth = FirebaseAuth.getInstance();

        // **Initialize Buttons** (Ensure correct spelling)
        btnEditProfile = findViewById(R.id.btnEditProfile);
        btnRentBicycle = findViewById(R.id.btnRentBicycle);
        btnManagePayment = findViewById(R.id.btnManagePayment);
        btnViewRentalInfo = findViewById(R.id.btnViewRentalInfo);
        btnTypeofBicycle = findViewById(R.id.btnTypeofBicycle); // ✅ FIXED: Correctly initialized
        btnLogout = findViewById(R.id.btnLogout);

        // **Check for Null References**
        if (btnEditProfile == null || btnRentBicycle == null || btnManagePayment == null ||
                btnViewRentalInfo == null || btnTypeofBicycle == null || btnLogout == null) {
            Toast.makeText(this, "Error: Some buttons are missing in XML!", Toast.LENGTH_LONG).show();
            return;
        }

        // **Set Button Click Listeners**
        btnEditProfile.setOnClickListener(v -> startActivity(new Intent(UserDashboardActivity.this, UserProfileActivity.class)));
        btnRentBicycle.setOnClickListener(v -> startActivity(new Intent(UserDashboardActivity.this, RentBicycleActivity.class)));
        btnManagePayment.setOnClickListener(v -> startActivity(new Intent(UserDashboardActivity.this, ManagePaymentActivity.class)));
        btnViewRentalInfo.setOnClickListener(v -> startActivity(new Intent(UserDashboardActivity.this, RentalHistoryActivity.class)));
        btnTypeofBicycle.setOnClickListener(v -> startActivity(new Intent(UserDashboardActivity.this, BicycleTypeActivity.class))); // ✅ FIXED

        // **Logout**
        btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            Toast.makeText(UserDashboardActivity.this, "Logged Out", Toast.LENGTH_SHORT).show();
            startActivity(new Intent(UserDashboardActivity.this, UserLoginActivity.class));
            finish();
        });
    }
}
