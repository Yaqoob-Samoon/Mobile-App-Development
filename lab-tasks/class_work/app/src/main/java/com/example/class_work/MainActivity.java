package com.example.class_work;

import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;
import android.widget.Toast;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private List<Student> students;
    private EditText name;
    private Spinner city,Gender;
    private Button save;
//    private StudentAdapter adapter;
    private ListView listView;
    private String[] city_data = {"Karachi","Lahore","Rawalpindi","Quatte","Gilgit","Hunza"};
    private String[] gender_data = {"Male","Female"};
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        init();

        ArrayAdapter<String> city_adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,city_data);
        city.setAdapter(city_adapter);

        ArrayAdapter<String> gender_adapter = new ArrayAdapter<>(this, android.R.layout.simple_list_item_1,gender_data);
        Gender.setAdapter(gender_adapter);

        StudentAdapter adapter = new StudentAdapter(this,students);
        listView.setAdapter(adapter);

        save.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                String std_name = name.getText().toString();
                String std_city = city.getSelectedItem().toString();
                String std_gender = Gender.getSelectedItem().toString();

                if(!std_name.isEmpty() && !std_name.trim().isEmpty())
                {
                    Student s = new Student(std_name,std_city,std_gender);
                    students.add(s);
                    adapter.notifyDataSetChanged();
                    Toast.makeText(getApplicationContext(),"INSERTED SUCCESSFULLY...!",Toast.LENGTH_LONG).show();
                }
                else{
                    Toast.makeText(MainActivity.this, "NOT INSERTED", Toast.LENGTH_SHORT).show();
                }
            }
        });

    }
    void init()
    {
        name = findViewById(R.id.edt_name);
        city = findViewById(R.id.sp_city);
        Gender = findViewById(R.id.sp_gander);
        save = findViewById(R.id.btn_save);
        listView = findViewById(R.id.list);
        students = new ArrayList<>();
    }
}