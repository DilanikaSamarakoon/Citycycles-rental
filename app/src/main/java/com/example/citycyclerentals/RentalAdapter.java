package com.example.citycyclerentals;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.BaseAdapter;
import java.util.List;

public class RentalAdapter extends BaseAdapter {

    private Context context;
    private List<RentalHistoryActivity.Rental> rentalList;

    public RentalAdapter(Context context, List<RentalHistoryActivity.Rental> rentalList) {
        this.context = context;
        this.rentalList = rentalList;
    }

    @Override
    public int getCount() {
        return rentalList != null ? rentalList.size() : 0;
    }

    @Override
    public Object getItem(int position) {
        return rentalList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.rental_item, parent, false);
        }

        // **Check if rentalList is empty**
        if (rentalList == null || rentalList.isEmpty()) {
            return convertView;
        }

        // **Get rental object**
        RentalHistoryActivity.Rental rental = rentalList.get(position);
        if (rental == null) return convertView;

        // **Find views in rental_item.xml**
        TextView bicycleId = convertView.findViewById(R.id.bicycleId);
        TextView startTime = convertView.findViewById(R.id.startTime);
        TextView endTime = convertView.findViewById(R.id.endTime);
        TextView cost = convertView.findViewById(R.id.cost);

        // **Ensure `rental.endTime` is not null**
        String endTimeText = (rental.endTime != null) ? rental.endTime : "N/A";

        // **Set text with safety checks**
        bicycleId.setText("Bicycle ID: " + rental.bicycleId);
        startTime.setText("Start: " + rental.startTime);
        endTime.setText("End: " + endTimeText);  // ✅ Fixed: Prevents null errors
        cost.setText("Cost: $" + rental.cost);

        return convertView;
    }
}
