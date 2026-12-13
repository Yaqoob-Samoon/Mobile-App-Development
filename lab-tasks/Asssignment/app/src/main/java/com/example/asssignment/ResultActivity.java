package com.example.asssignment;

import androidx.appcompat.app.AppCompatActivity;

import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.ImageView; // Import ImageView
import android.widget.LinearLayout;
import android.widget.TextView;
import java.util.Locale;

import com.example.asssignment.StudentModel;

public class ResultActivity extends AppCompatActivity {

    private ImageView ivProfilePic; // New ImageView
    private TextView tvName, tvDepartment, tvTotalMarks, tvPercentage;
    private LinearLayout llSubjectContainer;

    // We will use the Subject Row Item layout (item_subject_row.xml)

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // This is correct now, provided you updated the XML
        setContentView(R.layout.activity_result);

        // Initialize Views
        ivProfilePic = findViewById(R.id.iv_result_pic); // Initialize new image view
        tvName = findViewById(R.id.tv_result_name);
        tvDepartment = findViewById(R.id.tv_result_department);
        tvTotalMarks = findViewById(R.id.tv_total_marks);
        tvPercentage = findViewById(R.id.tv_percentage);
        llSubjectContainer = findViewById(R.id.ll_subject_details_container);

        // Get Student data from Intent
        StudentModel student = (StudentModel) getIntent().getSerializableExtra("student_data");

        if (student != null) {
            displayStudentData(student);
        } else {
            // Handle case where no data was passed
            tvName.setText("Error: No student data found.");
        }
    }

    private void displayStudentData(StudentModel student) {

        // Set Image
        if (student.getImageUriString() != null && !student.getImageUriString().isEmpty()) {
            ivProfilePic.setImageURI(Uri.parse(student.getImageUriString()));
        } else {
            ivProfilePic.setImageResource(android.R.drawable.ic_menu_camera);
        }

        // Display Student Info
        tvName.setText(String.format("Name: %s", student.getName()));
        tvDepartment.setText(String.format("Department: %s", student.getDepartment()));

        // Calculate Total Possible Marks
        int totalPossibleMarks = student.getSubjects().size() * 100;

        // Display Summary
        tvTotalMarks.setText(String.format(
                Locale.getDefault(),
                "%d / %d", // Just show the numbers, the TextView labels handle the text
                student.getTotalObtained(),
                totalPossibleMarks
        ));

        tvPercentage.setText(String.format(
                Locale.getDefault(),
                "%.2f%%",
                student.getPercentage()
        ));

        // Display Subject Breakdown using the row layout (item_subject_row.xml)
        LayoutInflater inflater = LayoutInflater.from(this);

        for (StudentModel.Subject subject : student.getSubjects()) {

            // Inflate the reusable row layout
            View subjectRow = inflater.inflate(R.layout.subject_row_item, llSubjectContainer, false);

            TextView name = subjectRow.findViewById(R.id.row_tvSubjectName);
            TextView total = subjectRow.findViewById(R.id.row_tvTotalMarks);
            TextView obtained = subjectRow.findViewById(R.id.row_tvObtainedMarks);
            TextView percent = subjectRow.findViewById(R.id.row_tvPercent);

            // Set the data for the row
            name.setText(subject.getName());
            total.setText(String.valueOf(subject.getTotalMarks()));
            obtained.setText(String.valueOf(subject.getObtainedMarks()));
            percent.setText(String.format(Locale.getDefault(), "%.0f%%", subject.getPercentage()));

            llSubjectContainer.addView(subjectRow);
        }
    }
}