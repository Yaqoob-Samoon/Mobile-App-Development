package com.example.fragmenthomework;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

// Note: The user provided com.example.fragapp, but using com.example.fragmenthomework
// based on the uploaded file structure.

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // EdgeToEdge.enable(this); // Optional, depending on your Android Studio template
        setContentView(R.layout.activity_main);

        // Get the Fragment Manager and start a transaction
        FragmentManager fm = getSupportFragmentManager();
        FragmentTransaction ft = fm.beginTransaction();

        // Add the three fragments dynamically to their respective containers
        ft.add(R.id.c1, new calculator());      // Fragment 1: Calculator
        ft.add(R.id.c2, new simpleform());      // Fragment 2: Simple Form
        ft.add(R.id.c3, new Gallery());         // Fragment 3: Gallery

        // Commit the transaction to display the fragments
        ft.commit();

        /* Optional: Cleanup for system bars if using EdgeToEdge
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });
        */
    }
}