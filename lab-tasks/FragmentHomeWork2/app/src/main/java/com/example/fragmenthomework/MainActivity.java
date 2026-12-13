package com.example.fragmenthomework;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.FragmentTransaction;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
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
    }
}