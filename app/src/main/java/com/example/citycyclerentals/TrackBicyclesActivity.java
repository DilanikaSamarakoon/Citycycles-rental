package com.example.citycyclerentals;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.ListView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.*;

import java.util.ArrayList;

public class TrackBicyclesActivity extends AppCompatActivity {

    ListView bicycleListView;
    Button btnRefresh;
    DatabaseReference databaseReference;
    ArrayList<String> bicycleList;
    ArrayAdapter<String> adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_track_bicycles);

        bicycleListView = findViewById(R.id.bicycleListView);
        btnRefresh = findViewById(R.id.btnRefresh);
        databaseReference = FirebaseDatabase.getInstance().getReference("bicycles");

        bicycleList = new ArrayList<>();
        adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1, bicycleList);
        bicycleListView.setAdapter(adapter);

        loadBicycleData();

        btnRefresh.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                loadBicycleData();
            }
        });
    }

    private void loadBicycleData() {
        databaseReference.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                bicycleList.clear();
                for (DataSnapshot bikeSnapshot : snapshot.getChildren()) {
                    String bikeInfo = "ID: " + bikeSnapshot.getKey() + " | Location: " + bikeSnapshot.child("location").getValue();
                    bicycleList.add(bikeInfo);
                }
                adapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(TrackBicyclesActivity.this, "Error: " + error.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}
