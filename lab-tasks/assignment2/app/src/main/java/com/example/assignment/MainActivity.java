package com.example.assignment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultCallback;
import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    EditText etName;
    Spinner spinnerDepartment;
    Button btnSelectImage, btnSubmit;
    ImageView ivImagePreview;
    Uri imageUri;

    // Array to hold the views for the 6 subjects
    View[] subjectViews = new View[6];
    EditText[] etSubjectNames = new EditText[6];
    EditText[] etTotalMarks = new EditText[6];
    EditText[] etObtainedMarks = new EditText[6];

    // Activity Result Launcher for picking an image
    ActivityResultLauncher<String> mGetContent = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            new ActivityResultCallback<Uri>() {
                @Override
                public void onActivityResult(Uri uri) {
                    if (uri != null) {
                        imageUri = uri;
                        ivImagePreview.setImageURI(imageUri);
                    }
                }
            });

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize main views
        etName = findViewById(R.id.etName);
        spinnerDepartment = findViewById(R.id.spinnerDepartment);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        ivImagePreview = findViewById(R.id.ivImagePreview);
        btnSubmit = findViewById(R.id.btnSubmit);

        // Initialize subject views
        int[] subjectViewIds = {R.id.subject1, R.id.subject2, R.id.subject3, R.id.subject4, R.id.subject5, R.id.subject6};
        for (int i = 0; i < 6; i++) {
            subjectViews[i] = findViewById(subjectViewIds[i]);
            etSubjectNames[i] = subjectViews[i].findViewById(R.id.etSubjectName);
            etTotalMarks[i] = subjectViews[i].findViewById(R.id.etTotalMarks);
            etObtainedMarks[i] = subjectViews[i].findViewById(R.id.etObtainedMarks);
        }

        // --- Setup Spinner ---
        // Create an ArrayAdapter using the string array and a default spinner layout
        ArrayAdapter<CharSequence> adapter = ArrayAdapter.createFromResource(this,
                R.array.department_array, android.R.layout.simple_spinner_item);
        // Specify the layout to use when the list of choices appears
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        // Apply the adapter to the spinner
        spinnerDepartment.setAdapter(adapter);

        // --- Setup Button Clicks ---
        btnSelectImage.setOnClickListener(v -> {
            // Launch the image picker
            mGetContent.launch("image/*");
        });

        btnSubmit.setOnClickListener(v -> {
            // Call the method to process and submit the form
            submitForm();
        });
    }

    private void submitForm() {
        // 1. Get main details
        String name = etName.getText().toString().trim();
        String department = spinnerDepartment.getSelectedItem().toString();
        String imageUriString = (imageUri != null) ? imageUri.toString() : null;

        // Basic Validation
        if (name.isEmpty()) {
            etName.setError("Name is required");
            etName.requestFocus();
            return;
        }

        if (imageUriString == null) {
            Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
            return;
        }

        // 2. Get subject details
        ArrayList<Subject> subjects = new ArrayList<>();
        for (int i = 0; i < 6; i++) {
            String subName = etSubjectNames[i].getText().toString().trim();
            String totalStr = etTotalMarks[i].getText().toString().trim();
            String obtainedStr = etObtainedMarks[i].getText().toString().trim();

            // Validate subjects
            if (subName.isEmpty()) {
                etSubjectNames[i].setError("Subject name required");
                etSubjectNames[i].requestFocus();
                return;
            }
            if (obtainedStr.isEmpty()) {
                etObtainedMarks[i].setError("Marks required");
                etObtainedMarks[i].requestFocus();
                return;
            }

            try {
                int total = Integer.parseInt(totalStr);
                int obtained = Integer.parseInt(obtainedStr);

                if (obtained > total) {
                    etObtainedMarks[i].setError("Obtained > Total");
                    etObtainedMarks[i].requestFocus();
                    return;
                }

                subjects.add(new Subject(subName, total, obtained));

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Please enter valid marks", Toast.LENGTH_SHORT).show();
                return;
            }
        }

        // 3. Create Student object
        Student student = new Student(name, department, imageUriString, subjects);

        // 4. Add to the static repository
        StudentRepository.studentList.add(student);

        // 5. Go to Results Activity
        Intent intent = new Intent(MainActivity.this, ResultsActivity.class);
        startActivity(intent);

        // Optional: Clear the form
        clearForm();
    }

    private void clearForm() {
        etName.setText("");
        spinnerDepartment.setSelection(0);
        ivImagePreview.setImageResource(android.R.drawable.ic_menu_gallery);
        imageUri = null;
        for (int i = 0; i < 6; i++) {
            etSubjectNames[i].setText("");
            etObtainedMarks[i].setText("");
        }
        etName.requestFocus();
    }
}