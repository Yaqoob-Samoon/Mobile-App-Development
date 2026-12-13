// File: AddStudentActivity.java
package com.example.student_card;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.MenuItem;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.widget.Toolbar;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class AddStudentActivity extends AppCompatActivity {

    // Form Elements
    private EditText etName;
    private Spinner spinnerDepartment;
    private Button btnSubmit, btnSelectPhoto;

    // Arrays to hold all the subject fields
    private final int NUM_SUBJECTS = 6;
    private EditText[] etSubjects = new EditText[NUM_SUBJECTS];
    private EditText[] etTotalMarks = new EditText[NUM_SUBJECTS];
    private EditText[] etObtainedMarks = new EditText[NUM_SUBJECTS];

    private Uri selectedImageUri = null;
    private ActivityResultLauncher<String> imagePickerLauncher;

    private final String DEFAULT_BUTTON_TEXT = "Select Photo (Using Default)";
    private final String PHOTO_SELECTED_TEXT = "Photo Selected! (Click to change)";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_student);

        Toolbar toolbar = findViewById(R.id.toolbar_add_student);
        setSupportActionBar(toolbar);
        if (getSupportActionBar() != null) {
            getSupportActionBar().setDisplayHomeAsUpEnabled(true);
            getSupportActionBar().setDisplayShowHomeEnabled(true);
        }

        initViews();
        setupSpinner();
        setupImagePicker();

        btnSubmit.setOnClickListener(v -> submitData());
        btnSelectPhoto.setOnClickListener(v -> imagePickerLauncher.launch("image/*"));
    }

    @Override
    public boolean onOptionsItemSelected(MenuItem item) {
        if (item.getItemId() == android.R.id.home) {
            finish();
            return true;
        }
        return super.onOptionsItemSelected(item);
    }

    private void initViews() {
        etName = findViewById(R.id.et_name);
        spinnerDepartment = findViewById(R.id.spinner_department);
        btnSubmit = findViewById(R.id.btn_submit);
        btnSelectPhoto = findViewById(R.id.btn_select_photo);
        btnSelectPhoto.setText(DEFAULT_BUTTON_TEXT);

        // Find all subject fields using their IDs
        // This relies on the IDs being sequential (et_subject_1, et_subject_2, etc.)
        for (int i = 0; i < NUM_SUBJECTS; i++) {
            int subjectResId = getResources().getIdentifier("et_subject_" + (i + 1), "id", getPackageName());
            int totalResId = getResources().getIdentifier("et_total_marks_" + (i + 1), "id", getPackageName());
            int obtainedResId = getResources().getIdentifier("et_obtained_marks_" + (i + 1), "id", getPackageName());

            etSubjects[i] = findViewById(subjectResId);
            etTotalMarks[i] = findViewById(totalResId);
            etObtainedMarks[i] = findViewById(obtainedResId);

            // Set default total marks
            if (etTotalMarks[i] != null) {
                etTotalMarks[i].setText("100");
            }
        }
    }

    private void setupSpinner() {
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(
                this, R.array.department_array, android.R.layout.simple_spinner_item
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerDepartment.setAdapter(adapter);
    }

    private void setupImagePicker() {
        imagePickerLauncher = registerForActivityResult(
                new ActivityResultContracts.GetContent(),
                uri -> {
                    if (uri != null) {
                        selectedImageUri = uri;
                        Toast.makeText(this, "Photo Selected!", Toast.LENGTH_SHORT).show();
                        btnSelectPhoto.setText(PHOTO_SELECTED_TEXT);
                        final int takeFlags = Intent.FLAG_GRANT_READ_URI_PERMISSION;
                        getContentResolver().takePersistableUriPermission(uri, takeFlags);
                    } else {
                        selectedImageUri = null;
                        Toast.makeText(this, "Photo selection canceled.", Toast.LENGTH_SHORT).show();
                        btnSelectPhoto.setText(DEFAULT_BUTTON_TEXT);
                    }
                }
        );
    }

    private void submitData() {
        String name = etName.getText().toString().trim();
        String department = spinnerDepartment.getSelectedItem().toString();

        if (name.isEmpty()) {
            Toast.makeText(this, "Please enter a student name.", Toast.LENGTH_SHORT).show();
            return;
        }

        List<SubjectPerformance> performances = new ArrayList<>();
        try {
            // Loop through all subject fields
            for (int i = 0; i < NUM_SUBJECTS; i++) {
                String subjectName = etSubjects[i].getText().toString().trim();
                String totalMarksStr = etTotalMarks[i].getText().toString().trim();
                String obtainedMarksStr = etObtainedMarks[i].getText().toString().trim();

                // *** IMPORTANT: Only add subjects that have a name ***
                if (!subjectName.isEmpty()) {
                    if (totalMarksStr.isEmpty() || obtainedMarksStr.isEmpty()) {
                        Toast.makeText(this, "Please fill marks for " + subjectName, Toast.LENGTH_SHORT).show();
                        return; // Stop submission
                    }

                    int totalMarks = Integer.parseInt(totalMarksStr);
                    int obtainedMarks = Integer.parseInt(obtainedMarksStr);

                    if (obtainedMarks > totalMarks) {
                        Toast.makeText(this, "Obtained marks cannot exceed total for " + subjectName, Toast.LENGTH_LONG).show();
                        return; // Stop submission
                    }

                    // Add valid subject to the list
                    performances.add(new SubjectPerformance(subjectName, totalMarks, obtainedMarks));
                }
            }

            // Check if at least one subject was added
            if (performances.isEmpty()) {
                Toast.makeText(this, "Please add at least one subject and its marks.", Toast.LENGTH_LONG).show();
                return;
            }

            // Get photo URI
            String photoUriString = (selectedImageUri != null) ?
                    selectedImageUri.toString() :
                    "android.resource://" + getPackageName() + "/" + R.drawable.ic_launcher_foreground;

            // Send all data back to MainActivity
            Intent resultIntent = new Intent();
            resultIntent.putExtra("STUDENT_NAME", name);
            resultIntent.putExtra("STUDENT_DEPT", department);
            resultIntent.putExtra("STUDENT_PHOTO_URI", photoUriString);
            // Pass the list of performances
            resultIntent.putExtra("STUDENT_PERFORMANCES", (Serializable) performances);

            setResult(RESULT_OK, resultIntent);
            finish();

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Please enter valid numbers for marks.", Toast.LENGTH_LONG).show();
        }
    }
}