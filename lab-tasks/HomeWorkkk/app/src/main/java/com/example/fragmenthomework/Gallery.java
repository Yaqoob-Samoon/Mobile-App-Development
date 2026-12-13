package com.example.fragmenthomework;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridView;
import android.widget.Toast;

public class Gallery extends Fragment {

    // IMPORTANT: Make sure these resources exist in your res/drawable folder!
    private final Integer[] imageIds = {
            R.drawable.pic_one,
            R.drawable.pic_two,
            R.drawable.pic_three
    };

    public Gallery() {
        // Required empty public constructor
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_gallery, container, false);

        GridView gridView = v.findViewById(R.id.grid_view_gallery);

        // Apply the custom adapter to populate the GridView
        gridView.setAdapter(new GalleryAdapter(getContext(), imageIds));

        // Set a click listener to show which image was clicked
        gridView.setOnItemClickListener((parent, view, position, id) -> {
            Toast.makeText(getContext(), "Picture " + (position + 1) + " Selected!", Toast.LENGTH_SHORT).show();
        });

        return v;
    }
}