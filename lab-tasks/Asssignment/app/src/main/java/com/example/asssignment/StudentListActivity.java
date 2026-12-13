package com.example.asssignment;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

public class StudentListActivity extends AppCompatActivity {

    RecyclerView recyclerView;
    StudentAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_student_list);

        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Create and set the adapter
        // We pass the static list from StudentData
        adapter = new StudentAdapter(this, StudentData.studentList);
        recyclerView.setAdapter(adapter);
    }

    @Override
    protected void onResume() {
        super.onResume();
        // Notify the adapter that data might have changed
        // This is useful if you come back to this activity
        if (adapter != null) {
            adapter.notifyDataSetChanged();
        }
    }
}