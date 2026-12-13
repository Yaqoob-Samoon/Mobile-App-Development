package com.example.fragmenthomework;

import android.annotation.SuppressLint;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class calculator extends Fragment {

    private EditText etNum1, etNum2;
    private TextView tvResult;

    public calculator() {
        // Required empty public constructor
    }

    @SuppressLint("MissingInflatedId")
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        View v = inflater.inflate(R.layout.fragment_calculator, container, false);

        // Initialize UI components
        etNum1 = v.findViewById(R.id.et_num1);
        etNum2 = v.findViewById(R.id.et_num2);
        tvResult = v.findViewById(R.id.tv_calculator_result);

        // Set click listeners for all operator buttons
        v.findViewById(R.id.btn_add).setOnClickListener(view -> calculate('+'));
        v.findViewById(R.id.btn_subtract).setOnClickListener(view -> calculate('-'));
        v.findViewById(R.id.btn_multiply).setOnClickListener(view -> calculate('*'));
        v.findViewById(R.id.btn_divide).setOnClickListener(view -> calculate('/'));

        return v;
    }

    private void calculate(char operator) {
        // Get text input and validate
        String sNum1 = etNum1.getText().toString();
        String sNum2 = etNum2.getText().toString();

        if (sNum1.isEmpty() || sNum2.isEmpty()) {
            Toast.makeText(getContext(), "Please enter both numbers", Toast.LENGTH_SHORT).show();
            return;
        }

        try {
            double num1 = Double.parseDouble(sNum1);
            double num2 = Double.parseDouble(sNum2);
            double result = 0;

            switch (operator) {
                case '+': result = num1 + num2; break;
                case '-': result = num1 - num2; break;
                case '*': result = num1 * num2; break;
                case '/':
                    if (num2 == 0) {
                        Toast.makeText(getContext(), "Error: Cannot divide by zero", Toast.LENGTH_SHORT).show();
                        tvResult.setText("Result: Division Error");
                        return;
                    }
                    result = num1 / num2;
                    break;
            }

            // Display the result on the same fragment
            tvResult.setText("Result: " + String.format("%.2f", result));

        } catch (NumberFormatException e) {
            Toast.makeText(getContext(), "Invalid number format", Toast.LENGTH_SHORT).show();
            tvResult.setText("Result: Invalid Input");
        }
    }
}