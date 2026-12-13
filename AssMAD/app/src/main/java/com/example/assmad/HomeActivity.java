package com.example.assmad;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hrms.R;

public class HomeActivity extends AppCompatActivity {
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_home);

        findViewById(R.id.card_view_directory).setOnClickListener(v ->
                startActivity(new Intent(this, EmployeeListActivity.class)));

        findViewById(R.id.card_add_new).setOnClickListener(v ->
                startActivity(new Intent(this, AddEmployeeActivity.class)));
    }
}