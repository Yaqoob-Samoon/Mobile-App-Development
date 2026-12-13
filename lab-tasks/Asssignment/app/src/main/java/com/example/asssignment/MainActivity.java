package com.example.asssignment;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.result.ActivityResultLauncher;
import androidx.activity.result.contract.ActivityResultContracts;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    private ImageView ivProfilePic;
    private Button btnSelectImage, btnSubmit;
    private EditText etName;
    private Spinner spinnerDepartment;

    private EditText etSub1Name, etSub1Marks;
    private EditText etSub2Name, etSub2Marks;
    private EditText etSub3Name, etSub3Marks;
    private EditText etSub4Name, etSub4Marks;
    private EditText etSub5Name, etSub5Marks;
    private EditText etSub6Name, etSub6Marks;

    private Uri selectedImageUri = null;

    private final ActivityResultLauncher<String> mGetContent = registerForActivityResult(
            new ActivityResultContracts.GetContent(),
            uri -> {
                if (uri != null) {
                    selectedImageUri = uri;
                    ivProfilePic.setImageURI(selectedImageUri);
                }
            }
    );

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // Initialize all views
        ivProfilePic = findViewById(R.id.ivProfilePic);
        btnSelectImage = findViewById(R.id.btnSelectImage);
        btnSubmit = findViewById(R.id.btnSubmit);
        etName = findViewById(R.id.etName);
        spinnerDepartment = findViewById(R.id.spinnerDepartment);

        etSub1Name = findViewById(R.id.etSub1Name);
        etSub1Marks = findViewById(R.id.etSub1Marks);
        etSub2Name = findViewById(R.id.etSub2Name);
        etSub2Marks = findViewById(R.id.etSub2Marks);
        etSub3Name = findViewById(R.id.etSub3Name);
        etSub3Marks = findViewById(R.id.etSub3Marks);
        etSub4Name = findViewById(R.id.etSub4Name);
        etSub4Marks = findViewById(R.id.etSub4Marks);
        etSub5Name = findViewById(R.id.etSub5Name);
        etSub5Marks = findViewById(R.id.etSub5Marks);
        etSub6Name = findViewById(R.id.etSub6Name);
        etSub6Marks = findViewById(R.id.etSub6Marks);

        // Image select button click
        btnSelectImage.setOnClickListener(v -> mGetContent.launch("image/*"));

        // Submit button click
        btnSubmit.setOnClickListener(v -> handleSubmitToResultActivity());
    }

    private void handleSubmitToResultActivity() {
        // --- Validation ---
        if (TextUtils.isEmpty(etName.getText().toString())) {
            etName.setError("Name is required");
            return;
        }
        if (selectedImageUri == null) {
            Toast.makeText(this, "Please select an image", Toast.LENGTH_SHORT).show();
            return;
        }

        // --- Create StudentModel ---
        String name = etName.getText().toString();
        // Assuming spinnerDepartment is populated correctly
        String department = spinnerDepartment.getSelectedItem() != null ?
                spinnerDepartment.getSelectedItem().toString() :
                "Unspecified";
        String imageUriString = selectedImageUri.toString();

        StudentModel student = new StudentModel(name, department, imageUriString);

        // Add subjects
        student.addSubject(new StudentModel.Subject(etSub1Name.getText().toString(), getMarks(etSub1Marks)));
        student.addSubject(new StudentModel.Subject(etSub2Name.getText().toString(), getMarks(etSub2Marks)));
        student.addSubject(new StudentModel.Subject(etSub3Name.getText().toString(), getMarks(etSub3Marks)));
        student.addSubject(new StudentModel.Subject(etSub4Name.getText().toString(), getMarks(etSub4Marks)));
        student.addSubject(new StudentModel.Subject(etSub5Name.getText().toString(), getMarks(etSub5Marks)));
        student.addSubject(new StudentModel.Subject(etSub6Name.getText().toString(), getMarks(etSub6Marks)));

        // Calculate total and percentage
        student.calculateResults();

        // --- Start ResultActivity ---
        Intent intent = new Intent(MainActivity.this, ResultActivity.class);

        // Pass the student object
        intent.putExtra("student_data", student);

        // ** CRITICAL FIX: Grant Read Permissions to the URI **
        if (selectedImageUri != null) {
            intent.addFlags(Intent.FLAG_GRANT_READ_URI_PERMISSION);
        }

        startActivity(intent);
    }

    // Helper function to safely parse marks (returns 0 if empty or invalid)
    private int getMarks(EditText et) {
        try {
            String text = et.getText().toString();
            if (TextUtils.isEmpty(text)) return 0;

            int marks = Integer.parseInt(text);
            if (marks > 100) return 100; // Cap at 100
            if (marks < 0) return 0;   // Floor at 0
            return marks;
        } catch (NumberFormatException e) {
            return 0; // Default to 0 if invalid input
        }
    }
}