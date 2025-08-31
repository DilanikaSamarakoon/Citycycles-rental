package com.example.citycyclerentals;

import android.app.AlertDialog;
import android.os.Bundle;
import android.widget.Button;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class ManagePaymentActivity extends AppCompatActivity {

    private Button btnSavePayment, btnUpdatePayment, btnDeletePayment;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_payment);

        // Initialize UI Elements
        btnSavePayment = findViewById(R.id.btnSavePayment);
        btnUpdatePayment = findViewById(R.id.btnUpdatePayment);
        btnDeletePayment = findViewById(R.id.btnDeletePayment);

        // Button Click Events - Only Show Messages
        btnSavePayment.setOnClickListener(v -> showMessage("Payment saved successfully!"));
        btnUpdatePayment.setOnClickListener(v -> showMessage("Payment updated successfully!"));
        btnDeletePayment.setOnClickListener(v -> showMessage("Payment deleted successfully!"));
    }

    private void showMessage(String message) {
        new AlertDialog.Builder(this)
                .setTitle("Success")
                .setMessage(message)
                .setPositiveButton("OK", (dialog, which) -> dialog.dismiss())
                .show();
    }
}
