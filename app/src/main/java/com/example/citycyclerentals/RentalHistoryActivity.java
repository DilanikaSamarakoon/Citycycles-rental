package com.example.citycyclerentals;

import android.os.Bundle;
import android.widget.ListView;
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
import java.util.ArrayList;

public class RentalHistoryActivity extends AppCompatActivity {

    private ListView listViewRentalHistory;
    private ArrayList<Rental> rentalList;
    private RentalAdapter rentalAdapter;
    private DatabaseReference databaseRentals;
    private FirebaseAuth mAuth;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_rental_history);

        // Initialize Firebase Authentication & Database
        mAuth = FirebaseAuth.getInstance();
        databaseRentals = FirebaseDatabase.getInstance().getReference("rentals");

        // Initialize UI Components
        listViewRentalHistory = findViewById(R.id.listViewRentalHistory);

        rentalList = new ArrayList<>();
        rentalAdapter = new RentalAdapter(this, rentalList);
        listViewRentalHistory.setAdapter(rentalAdapter);

        // Fetch rental history for the logged-in user
        loadRentalHistory();
    }

    private void loadRentalHistory() {
        FirebaseUser currentUser = mAuth.getCurrentUser();
        if (currentUser == null) {
            Toast.makeText(this, "User not logged in!", Toast.LENGTH_SHORT).show();
            return;
        }

        String userId = currentUser.getUid();

        databaseRentals.orderByChild("userId").equalTo(userId)
                .addValueEventListener(new ValueEventListener() {
                    @Override
                    public void onDataChange(@NonNull DataSnapshot snapshot) {
                        rentalList.clear();
                        for (DataSnapshot postSnapshot : snapshot.getChildren()) {
                            Rental rental = postSnapshot.getValue(Rental.class);
                            if (rental != null) {
                                rentalList.add(rental);
                            }
                        }
                        rentalAdapter.notifyDataSetChanged();
                    }

                    @Override
                    public void onCancelled(@NonNull DatabaseError error) {
                        Toast.makeText(RentalHistoryActivity.this, "Error fetching data!", Toast.LENGTH_SHORT).show();
                    }
                });
    }

    // Rental Model Class
    public static class Rental {
        public String rentalId, userId, bicycleId, startTime, endTime;
        public double cost;

        public Rental() {}

        public Rental(String rentalId, String userId, String bicycleId, String startTime, String endTime, double cost) {
            this.rentalId = rentalId;
            this.userId = userId;
            this.bicycleId = bicycleId;
            this.startTime = startTime;
            this.endTime = endTime;
            this.cost = cost;
        }
    }
}
