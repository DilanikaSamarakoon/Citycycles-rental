package com.example.citycyclerentals;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.auth.FirebaseAuth;

public class AdminDashboardActivity extends AppCompatActivity {

    private Button btnManageAdmins, btnManageCycles, btnRentalHistory, btnTrackBicycles, btnLogout;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_admin_dashboard);

        mAuth = FirebaseAuth.getInstance();

        // ✅ Initialize UI Elements
        btnManageAdmins = findViewById(R.id.btnManageAdmins);
        btnManageCycles = findViewById(R.id.btnManageCycles);
        btnRentalHistory = findViewById(R.id.btnRentalHistory);

        btnLogout = findViewById(R.id.btnLogout);

        // ✅ Manage Admins Button Click
        btnManageAdmins.setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, ManageAdminsActivity.class))
        );

        // ✅ Manage Cycles Button Click
        btnManageCycles.setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, ManageCyclesActivity.class))
        );

        // ✅ View Rental History Button Click
        btnRentalHistory.setOnClickListener(v ->
                startActivity(new Intent(AdminDashboardActivity.this, RentalHistoryActivity.class))
        );



        // ✅ Logout Button Click
        btnLogout.setOnClickListener(v -> {
            mAuth.signOut();
            Toast.makeText(AdminDashboardActivity.this, "Logged Out", Toast.LENGTH_SHORT).show();
            Intent intent = new Intent(AdminDashboardActivity.this, AdminLoginActivity.class);
            intent.setFlags(Intent.FLAG_ACTIVITY_NEW_TASK | Intent.FLAG_ACTIVITY_CLEAR_TASK);
            startActivity(intent);
            finish();
        });
    }
}
