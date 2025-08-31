package com.example.citycyclerentals;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;

import java.util.ArrayList;
import java.util.List;

public class RentBicycleActivity extends AppCompatActivity {

    private Spinner spinnerBicycles;
    private Button btnRentBicycle;
    private DatabaseReference databaseBicycles, databaseRentals;
    private FirebaseAuth mAuth;
    private FirebaseUser currentUser;
    private String selectedBicycle;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rent_bicycle);

        // Initialize Firebase
        mAuth = FirebaseAuth.getInstance();
        currentUser = mAuth.getCurrentUser();
        databaseBicycles = FirebaseDatabase.getInstance().getReference("bicycles");
        databaseRentals = FirebaseDatabase.getInstance().getReference("rentals");

        // Initialize UI elements
        spinnerBicycles = findViewById(R.id.spinnerBicycles);
        btnRentBicycle = findViewById(R.id.btnRentBicycle);

        // Load available bicycles
        loadAvailableBicycles();

        // Select Bicycle
        spinnerBicycles.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedBicycle = parent.getItemAtPosition(position).toString();
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
                selectedBicycle = null;
            }
        });

        // Rent Bicycle Button Click
        btnRentBicycle.setOnClickListener(v -> rentBicycle());
    }

    private void loadAvailableBicycles() {
        // Simulate available bicycles (You can fetch this from Firebase)
        List<String> bicycleList = new ArrayList<>();
        bicycleList.add("Mountain Bike");
        bicycleList.add("Road Bike");
        bicycleList.add("Electric Bike");
        bicycleList.add("Hybrid Bike");

        // Set adapter for Spinner
        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, bicycleList);
        spinnerBicycles.setAdapter(adapter);
    }

    private void rentBicycle() {
        if (currentUser == null || selectedBicycle == null) {
            Toast.makeText(this, "Error: Please select a bicycle!", Toast.LENGTH_SHORT).show();
            return;
        }

        String userId = currentUser.getUid();
        String rentalId = databaseRentals.push().getKey();

        Rental rental = new Rental(rentalId, userId, selectedBicycle, System.currentTimeMillis());

        databaseRentals.child(rentalId).setValue(rental)
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        Toast.makeText(RentBicycleActivity.this, "Bicycle Rented Successfully!", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(RentBicycleActivity.this, "Rental Failed!", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // Rental Data Model
    public static class Rental {
        public String rentalId, userId, bicycleType;
        public long timestamp;

        public Rental() {}

        public Rental(String rentalId, String userId, String bicycleType, long timestamp) {
            this.rentalId = rentalId;
            this.userId = userId;
            this.bicycleType = bicycleType;
            this.timestamp = timestamp;
        }
    }
}
