// File: MainActivity.java
package com.example.student_card;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.android.material.floatingactionbutton.FloatingActionButton;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private StudentCardAdapter adapter;
    private List<Student> studentList;
    private FloatingActionButton fabAddStudent;
    private ActivityResultLauncher<Intent> addStudentLauncher;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        initViews();
        setupRecyclerView();
        setupActivityLauncher();

        fabAddStudent.setOnClickListener(v -> {
            Intent intent = new Intent(MainActivity.this, AddStudentActivity.class);
            addStudentLauncher.launch(intent);
        });
    }

    private void initViews() {
        recyclerView = findViewById(R.id.rv_student_cards);
        fabAddStudent = findViewById(R.id.fab_add_student);
        studentList = new ArrayList<>();
    }

    private void setupRecyclerView() {
        adapter = new StudentCardAdapter(studentList);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        adapter.setOnItemLongClickListener(position -> {
            String studentName = studentList.get(position).getName();
            adapter.deleteItem(position);
            Toast.makeText(MainActivity.this, studentName + " deleted.", Toast.LENGTH_SHORT).show();
        });
    }

    private void setupActivityLauncher() {
        addStudentLauncher = registerForActivityResult(
                new ActivityResultContracts.StartActivityForResult(),
                result -> {
                    if (result.getResultCode() == RESULT_OK && result.getData() != null) {
                        Intent data = result.getData();
                        String name = data.getStringExtra("STUDENT_NAME");
                        String department = data.getStringExtra("STUDENT_DEPT");
                        String photoUriString = data.getStringExtra("STUDENT_PHOTO_URI");

                        // *** THIS IS THE KEY CHANGE ***
                        // Get the list of performances
                        List<SubjectPerformance> performances = (List<SubjectPerformance>) data.getSerializableExtra("STUDENT_PERFORMANCES");

                        // Create the new student with the list
                        if (performances != null && !performances.isEmpty()) {
                            Student newStudent = new Student(name, department, photoUriString, performances);
                            studentList.add(0, newStudent);
                            adapter.notifyItemInserted(0);
                            recyclerView.scrollToPosition(0);
                            Toast.makeText(this, name + " added successfully!", Toast.LENGTH_SHORT).show();
                        } else {
                            Toast.makeText(this, "Failed to add student: No subject data.", Toast.LENGTH_LONG).show();
                        }
                    }
                }
        );
    }
}