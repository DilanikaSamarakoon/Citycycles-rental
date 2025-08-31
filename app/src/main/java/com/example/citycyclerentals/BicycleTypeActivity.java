package com.example.citycyclerentals;

import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class BicycleTypeActivity extends AppCompatActivity {

    private ImageView imgBicycle1, imgBicycle2;
    private TextView txtBicycle1, txtBicycle2;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_bicycle_type); // Ensure the correct layout file is set

        // **Initialize UI Elements**
        imgBicycle1 = findViewById(R.id.imgBicycle1);
        imgBicycle2 = findViewById(R.id.imgBicycle2);
        txtBicycle1 = findViewById(R.id.txtBicycle1);
        txtBicycle2 = findViewById(R.id.txtBicycle2);

        // ✅ **Check for Null References**
        if (imgBicycle1 == null || imgBicycle2 == null || txtBicycle1 == null || txtBicycle2 == null) {
            Log.e("BicycleTypeActivity", "One or more views are missing in XML!");
            Toast.makeText(this, "Error: Some images/text are missing in XML!", Toast.LENGTH_LONG).show();
            return;
        }

        // **Set Click Listeners**
        imgBicycle1.setOnClickListener(v -> selectBicycle("Mountain Bike"));
        imgBicycle2.setOnClickListener(v -> selectBicycle("Road Bike"));
    }

    private void selectBicycle(String bikeType) {
        Toast.makeText(this, bikeType + " selected!", Toast.LENGTH_SHORT).show();

        // Navigate to another activity if needed
        Intent intent = new Intent(BicycleTypeActivity.this, BicycleTypeActivity.class);
        intent.putExtra("bikeType", bikeType);
        startActivity(intent);
    }
}
