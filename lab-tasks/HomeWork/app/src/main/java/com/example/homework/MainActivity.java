package com.example.homework; // You'd change the package name for a new project

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;

public class MainActivity extends AppCompatActivity {

    EditText num1EditText, num2EditText, operatorEditText;
    Button calculateButton;
    TextView resultTextView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        // Ensure you have an activity_calculator.xml layout file
        setContentView(R.layout.activity_main);
        init();

        calculateButton.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                performCalculation();
            }
        });
    }

    // --- Initialization Method ---
    void init() {
        // You must ensure these IDs exist in your activity_calculator.xml layout
        num1EditText = findViewById(R.id.Edt_num1);
        num2EditText = findViewById(R.id.Edt_num2);
        operatorEditText = findViewById(R.id.Edt_operator);
        calculateButton = findViewById(R.id.btn_calculate);
        resultTextView = findViewById(R.id.txt_result);
    }

    // --- Calculation Logic Method ---
    private void performCalculation() {
        try {
            // 1. Get input as strings
            String num1Str = num1EditText.getText().toString();
            String num2Str = num2EditText.getText().toString();
            String operator = operatorEditText.getText().toString().trim();

            // 2. Validate input
            if (num1Str.isEmpty() || num2Str.isEmpty() || operator.isEmpty()) {
                Toast.makeText(this, "Please enter both numbers and an operator (+, -, *, /)", Toast.LENGTH_SHORT).show();
                return;
            }

            // 3. Convert numbers to double
            double num1 = Double.parseDouble(num1Str);
            double num2 = Double.parseDouble(num2Str);
            double result = 0.0;

            // 4. Perform operation based on operator
            switch (operator) {
                case "+":
                    result = num1 + num2;
                    break;
                case "-":
                    result = num1 - num2;
                    break;
                case "*":
                    result = num1 * num2;
                    break;
                case "/":
                    if (num2 != 0) {
                        result = num1 / num2;
                    } else {
                        Toast.makeText(this, "Cannot divide by zero!", Toast.LENGTH_LONG).show();
                        resultTextView.setText("Error: Division by zero");
                        return;
                    }
                    break;
                default:
                    Toast.makeText(this, "Invalid operator. Use +, -, *, or /", Toast.LENGTH_LONG).show();
                    resultTextView.setText("Error: Invalid Operator");
                    return;
            }

            // 5. Display the result
            String resultText = "Calculation:\n" + num1Str + " " + operator + " " + num2Str + " = " + result;
            resultTextView.setText(resultText);

            // Show a Toast message
            Toast.makeText(this, "Result: " + result, Toast.LENGTH_SHORT).show();

            // 6. Clear input fields (optional, but requested by your original form logic)
            num1EditText.setText("");
            num2EditText.setText("");
            operatorEditText.setText("");

        } catch (NumberFormatException e) {
            Toast.makeText(this, "Invalid number format. Please enter valid numbers.", Toast.LENGTH_LONG).show();
            resultTextView.setText("Error: Invalid Number");
        }
    }
}