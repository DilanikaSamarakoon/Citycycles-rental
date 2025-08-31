package com.example.citycyclerentals;

import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class RentBikeActivity extends AppCompatActivity {

    Spinner bikeTypeSpinner, rentalDurationSpinner;
    Button btnConfirmRental, btnBackToDashboard;
    TextView selectedBikeText, selectedDurationText;

    String[] bikeTypes = {"Standard Bike", "Electric Bike", "Mountain Bike"};
    String[] rentalDurations = {"1 Hour", "3 Hours", "1 Day", "1 Week"};

    String selectedBike = "Standard Bike"; // Default selection
    String selectedDuration = "1 Hour"; // Default selection

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rent_bike);

        bikeTypeSpinner = findViewById(R.id.bikeTypeSpinner);
        rentalDurationSpinner = findViewById(R.id.rentalDurationSpinner);
        btnConfirmRental = findViewById(R.id.btnConfirmRental);
        btnBackToDashboard = findViewById(R.id.btnBackToDashboard);
        selectedBikeText = findViewById(R.id.selectedBikeText);
        selectedDurationText = findViewById(R.id.selectedDurationText);

        // Set up bike type spinner
        ArrayAdapter<String> bikeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, bikeTypes);
        bikeTypeSpinner.setAdapter(bikeAdapter);
        bikeTypeSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedBike = bikeTypes[position];
                selectedBikeText.setText("Selected Bike: " + selectedBike);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Set up rental duration spinner
        ArrayAdapter<String> durationAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, rentalDurations);
        rentalDurationSpinner.setAdapter(durationAdapter);
        rentalDurationSpinner.setOnItemSelectedListener(new AdapterView.OnItemSelectedListener() {
            @Override
            public void onItemSelected(AdapterView<?> parent, View view, int position, long id) {
                selectedDuration = rentalDurations[position];
                selectedDurationText.setText("Selected Duration: " + selectedDuration);
            }

            @Override
            public void onNothingSelected(AdapterView<?> parent) {
            }
        });

        // Confirm rental button
        btnConfirmRental.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                if (selectedBike != null && selectedDuration != null) {
                    Toast.makeText(RentBikeActivity.this, "Bike Rental Confirmed\n" +
                            selectedBike + " for " + selectedDuration, Toast.LENGTH_LONG).show();
                    finish(); // Close the activity after confirmation
                } else {
                    Toast.makeText(RentBikeActivity.this, "Please select bike type and duration", Toast.LENGTH_SHORT).show();
                }
            }
        });

        // Back to Dashboard button
        btnBackToDashboard.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish(); // Closes current activity and returns to Dashboard
            }
        });
    }
}
