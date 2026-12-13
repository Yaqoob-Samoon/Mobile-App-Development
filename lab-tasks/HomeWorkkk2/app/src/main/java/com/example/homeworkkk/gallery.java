package com.example.homeworkkk;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.Toast;

public class gallery extends Fragment {

    // Ensure these exist in res/drawable!
    private final Integer[] imageIds = {
            R.drawable.img1,
            R.drawable.img2,
            R.drawable.img3,
            R.drawable.img4
    };

    public gallery() {
        // Required empty public constructor
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        View v = inflater.inflate(R.layout.fragment_gallery, container, false);

        GridView gridView = v.findViewById(R.id.grid_view_gallery);
        gridView.setAdapter(new galleryAdapter(getContext(), imageIds));

        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(getContext(), "Asset " + (position + 1) + " Viewed", Toast.LENGTH_SHORT).show();
        });

        return v;
    }
}