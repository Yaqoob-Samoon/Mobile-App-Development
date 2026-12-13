package com.example.fragmenthomework;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;

public class simpleform extends Fragment {

    public simpleform() {
        // Required empty public constructor
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_simpleform, container, false);

        // Initialize UI components
        EditText etName = v.findViewById(R.id.et_name);
        EditText etAge = v.findViewById(R.id.et_age);
        EditText etEmail = v.findViewById(R.id.et_email); // New Field 5 (Email)
        Spinner spinnerProfession = v.findViewById(R.id.spinner_profession); // New Spinner
        Button btnSubmit = v.findViewById(R.id.btn_submit_form);
        TextView tvResult = v.findViewById(R.id.tv_form_result);

        // Setup the Spinner with options (hardcoded array as we cannot create resource files)
        String[] professions = new String[]{"Select Profession", "Engineer", "Designer", "Student", "Other"};
        ArrayAdapter<String> adapter = new ArrayAdapter<>(
                getContext(),
                android.R.layout.simple_spinner_item,
                professions
        );
        adapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinnerProfession.setAdapter(adapter);

        btnSubmit.setOnClickListener(view -> {
            String name = etName.getText().toString().trim();
            String age = etAge.getText().toString().trim();
            String email = etEmail.getText().toString().trim();
            String profession = spinnerProfession.getSelectedItem().toString();

            // Simple validation for all required fields
            if (name.isEmpty() || age.isEmpty() || email.isEmpty() || profession.equals("Select Profession")) {
                Toast.makeText(getContext(), "Please fill in all fields and select a profession", Toast.LENGTH_LONG).show();
            } else {
                // Display the comprehensive result
                String result = "Form Submitted:\n" +
                        "Name: " + name + "\n" +
                        "Age: " + age + " years old\n" +
                        "Email: " + email + "\n" +
                        "Profession: " + profession;

                tvResult.setText(result);
                Toast.makeText(getContext(), "Details for " + name + " saved!", Toast.LENGTH_SHORT).show();
            }
        });

        return v;
    }
}