package com.example.citycyclerentals;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Toast;
import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.database.DataSnapshot;
import com.google.firebase.database.DatabaseError;
import com.google.firebase.database.DatabaseReference;
import com.google.firebase.database.FirebaseDatabase;
import com.google.firebase.database.ValueEventListener;
import java.util.ArrayList;

public class ManageCyclesActivity extends AppCompatActivity {

    EditText etCycleName, etCycleType, etCyclePrice;
    Button btnAddCycle;
    ListView listViewCycles;
    ArrayList<Cycle> cycleList;
    CycleAdapter cycleAdapter;
    DatabaseReference databaseCycles;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_manage_cycles);

        // Initialize Firebase Database
        databaseCycles = FirebaseDatabase.getInstance().getReference("cycles");

        // Initialize UI Elements
        etCycleName = findViewById(R.id.etCycleName);
        etCycleType = findViewById(R.id.etCycleType);
        etCyclePrice = findViewById(R.id.etCyclePrice);
        btnAddCycle = findViewById(R.id.btnAddCycle);
        listViewCycles = findViewById(R.id.listViewCycles);

        cycleList = new ArrayList<>();
        cycleAdapter = new CycleAdapter(this, cycleList);
        listViewCycles.setAdapter(cycleAdapter);

        // Fetch and display existing cycles
        loadCycles();

        // Add New Cycle
        btnAddCycle.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                addCycle();
            }
        });
    }

    private void loadCycles() {
        databaseCycles.addValueEventListener(new ValueEventListener() {
            @Override
            public void onDataChange(@NonNull DataSnapshot snapshot) {
                cycleList.clear();
                for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                    Cycle cycle = postSnapshot.getValue(Cycle.class);
                    cycleList.add(cycle);
                }
                cycleAdapter.notifyDataSetChanged();
            }

            @Override
            public void onCancelled(@NonNull DatabaseError error) {
                Toast.makeText(ManageCyclesActivity.this, "Error fetching data!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void addCycle() {
        String name = etCycleName.getText().toString().trim();
        String type = etCycleType.getText().toString().trim();
        String price = etCyclePrice.getText().toString().trim();

        if (name.isEmpty() || type.isEmpty() || price.isEmpty()) {
            Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
            return;
        }

        String id = databaseCycles.push().getKey();
        Cycle cycle = new Cycle(id, name, type, price);
        databaseCycles.child(id).setValue(cycle);

        Toast.makeText(this, "Cycle Added!", Toast.LENGTH_SHORT).show();
        etCycleName.setText("");
        etCycleType.setText("");
        etCyclePrice.setText("");
    }
}
