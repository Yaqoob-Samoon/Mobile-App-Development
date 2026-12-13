package com.example.studentresultcards; // IMPORTANT: Replace with your actual package name

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Primary Input Fields
    private EditText nameInput, departmentInput;
    private ImageView stdPicInput;
    private Button selectPicButton, addCardButton;

    // Subject Input Fields (6 subjects * 3 fields each = 18 fields)
    private EditText[] subjectInputs = new EditText[6];
    private EditText[] totalInputs = new EditText[6];
    private EditText[] obtainInputs = new EditText[6];

    // RecyclerView components
    private RecyclerView recyclerView;
    private StudentAdapter adapter;
    private List<Student> studentList;

    private Uri selectedImageUri;

    // Activity Result Launcher for selecting an image
    private final ActivityResultLauncher<String> mGetContent =
            registerForActivityResult(new ActivityResultContracts.GetContent(), uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    stdPicInput.setImageURI(uri);
                    // Persist read permission for the URI (Crucial for RecyclerView display)
                    final int takeFlags = Intent.FLAG_GRANT_READ_URI_PERMISSION;
                    getContentResolver().takePersistableUriPermission(uri, takeFlags);
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize Primary Views
        nameInput = findViewById(R.id.input_name);
        departmentInput = findViewById(R.id.input_department);
        stdPicInput = findViewById(R.id.input_std_pic);
        selectPicButton = findViewById(R.id.btn_select_pic);
        addCardButton = findViewById(R.id.btn_add_card);

        // 2. Initialize Subject Input Arrays
        for (int i = 0; i < 6; i++) {
            // Subject EditTexts (input_sub_1 to input_sub_6)
            subjectInputs[i] = findViewById(getResources().getIdentifier("input_sub_" + (i + 1), "id", getPackageName()));
            // Total EditTexts (input_total_1 to input_total_6)
            totalInputs[i] = findViewById(getResources().getIdentifier("input_total_" + (i + 1), "id", getPackageName()));
            // Obtain EditTexts (input_obtain_1 to input_obtain_6)
            obtainInputs[i] = findViewById(getResources().getIdentifier("input_obtain_" + (i + 1), "id", getPackageName()));
        }

        // 3. Setup RecyclerView
        recyclerView = findViewById(R.id.recycler_view_cards);
        studentList = new ArrayList<>();
        adapter = new StudentAdapter(this, studentList);

        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView.setAdapter(adapter);

        // 4. Handle Button Clicks
        selectPicButton.setOnClickListener(v -> mGetContent.launch("image/*"));
        addCardButton.setOnClickListener(v -> addStudentCard());
    }

    private void addStudentCard() {
        String name = nameInput.getText().toString().trim();
        String department = departmentInput.getText().toString().trim();

        if (name.isEmpty() || department.isEmpty() || selectedImageUri == null) {
            Toast.makeText(this, "Please enter Name, Department, and select a Picture.", Toast.LENGTH_LONG).show();
            return;
        }

        // Arrays to hold the data collected from the 6 rows of inputs
        String[] subjects = new String[6];
        String[] totals = new String[6];
        String[] obtains = new String[6];
        String[] percentages = new String[6];

        // Loop through inputs, validate, calculate, and store the data
        for (int i = 0; i < 6; i++) {
            String sub = subjectInputs[i].getText().toString().trim();
            String totalStr = totalInputs[i].getText().toString().trim();
            String obtainStr = obtainInputs[i].getText().toString().trim();

            // Basic validation for marks
            if (sub.isEmpty() || totalStr.isEmpty() || obtainStr.isEmpty()) {
                Toast.makeText(this, "Please fill all mark fields for subject " + (i + 1), Toast.LENGTH_SHORT).show();
                return; // Stop if any mark field is empty
            }

            try {
                int total = Integer.parseInt(totalStr);
                int obtained = Integer.parseInt(obtainStr);

                if (obtained > total) {
                    Toast.makeText(this, sub + ": Obtained marks cannot be greater than Total marks.", Toast.LENGTH_LONG).show();
                    return; // Stop if obtained > total
                }

                // Calculation: (Obtained / Total) * 100
                double percent = (double) obtained / total * 100;

                // Store data
                subjects[i] = sub;
                totals[i] = totalStr;
                obtains[i] = obtainStr;
                percentages[i] = String.format("%.2f%%", percent); // Format to 2 decimal places with a percent sign

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Invalid number entered for marks in " + sub, Toast.LENGTH_LONG).show();
                return;
            }
        }

        // Create the new Student object
        Student newStudent = new Student(name, department, selectedImageUri, subjects, totals, obtains, percentages);

        // Add to list and notify adapter
        studentList.add(newStudent);
        adapter.notifyItemInserted(studentList.size() - 1);

        // Clear inputs for next entry
        nameInput.setText("");
        departmentInput.setText("");
        // Clear all obtain marks
        for (EditText et : obtainInputs) {
            et.setText("");
        }
        stdPicInput.setImageURI(null);
        selectedImageUri = null;
        Toast.makeText(this, "Card added successfully! Scroll down to view.", Toast.LENGTH_SHORT).show();
    }
}