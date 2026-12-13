package com.example.homework;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class splashscreen extends AppCompatActivity {

    private static final int SPLASH_DURATION = 5000; // 5 seconds

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_splashscreen);

        // This handler switches the activity after the defined duration
        new Handler(Looper.getMainLooper()).postDelayed(new Runnable() {
            @Override
            public void run() {
                // Start the MainActivity (your calculator)
                Intent intent = new Intent(splashscreen.this, MainActivity.class);
                startActivity(intent);

                // Finish the splash screen so the user can't go back
                finish();
            }
        }, SPLASH_DURATION);
    }
}