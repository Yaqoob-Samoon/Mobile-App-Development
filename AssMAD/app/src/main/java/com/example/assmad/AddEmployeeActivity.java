package com.example.assmad;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

import com.example.hrms.R;
import com.google.gson.JsonObject;
import retrofit2.Call;
import retrofit2.Callback;
import retrofit2.Response;

public class AddEmployeeActivity extends AppCompatActivity {
    EditText etFirstName, etLastName, etEmail, etPhone, etJobId, etSalary, etDeptId;
    Button btnSave;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_employee);

        etFirstName = findViewById(R.id.et_first_name);
        etLastName = findViewById(R.id.et_last_name);
        etEmail = findViewById(R.id.et_email);
        etPhone = findViewById(R.id.et_phone);
        etJobId = findViewById(R.id.et_job_id);
        etSalary = findViewById(R.id.et_salary);
        etDeptId = findViewById(R.id.et_dept_id);
        btnSave = findViewById(R.id.btn_save);

        btnSave.setOnClickListener(v -> saveEmployee());
    }

    private void saveEmployee() {
        String fName = etFirstName.getText().toString();
        String lName = etLastName.getText().toString();
        String email = etEmail.getText().toString();
        String phone = etPhone.getText().toString();
        String job = etJobId.getText().toString();
        String salStr = etSalary.getText().toString();
        String deptStr = etDeptId.getText().toString();

        if (lName.isEmpty() || job.isEmpty() || email.isEmpty()) {
            Toast.makeText(this, "Fill required fields", Toast.LENGTH_SHORT).show();
            return;
        }

        double sal = salStr.isEmpty() ? 0 : Double.parseDouble(salStr);
        int dept = deptStr.isEmpty() ? 0 : Integer.parseInt(deptStr);

        EmployeeRequest req = new EmployeeRequest(fName, lName, email, phone, job, sal, dept);

        RetrofitClient.getApiService().createEmployee(req).enqueue(new Callback<JsonObject>() {
            @Override
            public void onResponse(Call<JsonObject> call, Response<JsonObject> response) {
                if(response.isSuccessful()) {
                    Toast.makeText(AddEmployeeActivity.this, "Success!", Toast.LENGTH_SHORT).show();
                    finish();
                } else {
                    Toast.makeText(AddEmployeeActivity.this, "Check Job ID/Dept ID", Toast.LENGTH_LONG).show();
                }
            }
            @Override
            public void onFailure(Call<JsonObject> call, Throwable t) {
                Toast.makeText(AddEmployeeActivity.this, "Error: " + t.getMessage(), Toast.LENGTH_SHORT).show();
            }
        });
    }
}