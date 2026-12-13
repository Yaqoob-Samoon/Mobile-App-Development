package com.example.myapplication;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

public class MainActivity extends AppCompatActivity {

    EditText name,address,email,phone;
    Button submit;
    TextView result;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        init();

        submit.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Toast.makeText(getApplicationContext(),"Name : "+name.getText().toString()+
                        " Email : "+email.getText().toString()+" Address : "+address.getText().toString()+"" +
                        " Phone : "+phone.getText().toString(),Toast.LENGTH_LONG).show();

                result.setText(name.getText().toString()+"\n"+address.getText().toString()+"\n" +
                        phone.getText().toString()+"\n"+email.getText().toString());
                name.setText("");
                phone.setText("");
                email.setText("");
                address.setText("");


            }
        });
    }
    void init()
    {
        name = findViewById(R.id.Edt_name);
        address = findViewById(R.id.Edt_address);
        email = findViewById(R.id.Edt_email);
        phone = findViewById(R.id.Edt_phone);
        submit = findViewById(R.id.btn_submit);
        result = findViewById(R.id.txt_result);
    }
}