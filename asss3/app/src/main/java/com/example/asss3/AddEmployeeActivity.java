package com.example.asss3;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddEmployeeActivity extends AppCompatActivity {
    EditText etFirst, etLast, etEmail, etPhone, etJob, etSal, etDept;
    Button btnSubmit;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        // 1. Link to Layout
        setContentView(R.layout.activity_add_employee);

        // 2. Initialize Views
        etFirst = findViewById(R.id.input_first);
        etLast = findViewById(R.id.input_last);
        etEmail = findViewById(R.id.input_email);
        etPhone = findViewById(R.id.input_phone);
        etJob = findViewById(R.id.input_job);
        etSal = findViewById(R.id.input_salary);
        etDept = findViewById(R.id.input_dept);
        btnSubmit = findViewById(R.id.btn_submit);

        // 3. SAFETY CHECK: Prevents Crash if ID is wrong
        if (btnSubmit == null) {
            Toast.makeText(this, "Error: Button not found! Check XML IDs.", Toast.LENGTH_LONG).show();
            return; // Stop here to prevent crash
        }

        // 4. Set Click Listener
        btnSubmit.setOnClickListener(v -> submitData());
    }

    private void submitData() {
        // Safety check for inputs
        if(etFirst == null || etLast == null) {
            Toast.makeText(this, "Error: Input fields not found.", Toast.LENGTH_SHORT).show();
            return;
        }

        String first = etFirst.getText().toString();
        String last = etLast.getText().toString();
        String email = etEmail.getText().toString();
        String phone = etPhone.getText().toString();
        String job = etJob.getText().toString();

        if(last.isEmpty() || job.isEmpty()) {
            Toast.makeText(this, "Last Name & Job ID Required", Toast.LENGTH_SHORT).show();
            return;
        }

        double salary = 0;
        int dept = 0;

        try {
            if (!etSal.getText().toString().isEmpty())
                salary = Double.parseDouble(etSal.getText().toString());
            if (!etDept.getText().toString().isEmpty())
                dept = Integer.parseInt(etDept.getText().toString());
        } catch (NumberFormatException e) {
            // Ignore invalid numbers
        }

        EmployeeRequest req = new EmployeeRequest(first, last, email, phone, job, salary, dept);

        RetrofitClient.getApiService().createEmployee(req).enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if(response.isSuccessful()) {
                    Toast.makeText(AddEmployeeActivity.this, "Saved Successfully!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(AddEmployeeActivity.this, "Server Rejected: Check IDs", Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                Toast.makeText(AddEmployeeActivity.this, "Network Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}