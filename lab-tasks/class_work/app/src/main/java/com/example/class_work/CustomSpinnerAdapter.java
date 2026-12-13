package com.example.class_work;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;

import java.util.ArrayList;

public class CustomSpinnerAdapter extends ArrayAdapter<String> {

    private Context context;
    private ArrayList<String> items;

    public CustomSpinnerAdapter(@NonNull Context context, ArrayList<String> items) {
        // Pass the context, a default layout (can be anything), and the data list
        super(context, 0, items);
        this.context = context;
        this.items = items;
    }

    // This defines the look of the item when it is *selected* in the Spinner (the closed state)
    @NonNull
    @Override
    public View getView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return createView(position, convertView, parent, R.layout.custom_spinner_item);
    }

    // This defines the look of the items in the *dropdown list* when the Spinner is open
    @Override
    public View getDropDownView(int position, @Nullable View convertView, @NonNull ViewGroup parent) {
        return createView(position, convertView, parent, R.layout.custom_spinner_item);
    }

    // Helper method to inflate the view and set the text
    private View createView(int position, View convertView, ViewGroup parent, int layoutResource) {
        if (convertView == null) {
            convertView = LayoutInflater.from(context).inflate(layoutResource, parent, false);
        }

        TextView textView = convertView.findViewById(R.id.spinner_text);

        // Get the data item for this position
        String item = items.get(position);
        if (item != null) {
            textView.setText(item);
        }

        return convertView;
    }
}