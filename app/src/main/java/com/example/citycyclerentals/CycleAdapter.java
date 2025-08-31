package com.example.citycyclerentals;

import android.app.Activity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import android.widget.BaseAdapter;
import java.util.List;

public class CycleAdapter extends BaseAdapter {
    private Activity context;
    private List<Cycle> cycleList;

    public CycleAdapter(Activity context, List<Cycle> cycleList) {
        this.context = context;
        this.cycleList = cycleList;
    }

    @Override
    public int getCount() {
        return cycleList.size();
    }

    @Override
    public Object getItem(int position) {
        return cycleList.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(R.layout.item_cycle, parent, false);
        }

        Cycle cycle = cycleList.get(position);

        TextView txtCycleName = convertView.findViewById(R.id.txtCycleName);
        TextView txtCycleType = convertView.findViewById(R.id.txtCycleType);
        TextView txtCyclePrice = convertView.findViewById(R.id.txtCyclePrice);

        txtCycleName.setText("Name: " + cycle.name);
        txtCycleType.setText("Type: " + cycle.type);
        txtCyclePrice.setText("Price: $" + cycle.price);

        return convertView;
    }
}
