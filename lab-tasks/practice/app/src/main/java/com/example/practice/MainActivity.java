package com.example.practice;

import android.os.Bundle;
import android.widget.TextView;
import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    // Step 1: Declare our views and list
    private RecyclerView recyclerView , recyclerView1;
    private TextView textView;

    private List<String> students; // List to store names
    private List<Student> list;
    private  MyAdapter adapter;
    private StudentAdapter studentAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main); // Step 2: Connect to XML

        init();

        list.add(new Student("A","MAD","Karachi","a@gmail.com"));
        list.add(new Student("B","MAD","Karachi","c@gmail.com"));
        list.add(new Student("D","MAD","Karachi","b@gmail.com"));
        list.add(new Student("C","MAD","Karachi","d@gmail.com"));
        list.add(new Student("E","MAD","Karachi","e@gmail.com"));
        list.add(new Student("F","MAD","Karachi","f@gmail.com"));
        list.add(new Student("G","MAD","Karachi","g@gmail.com"));
        list.add(new Student("H","MAD","Karachi","h@gmail.com"));
        list.add(new Student("I","MAD","Karachi","i@gmail.com"));
        list.add(new Student("J","MAD","Karachi","j@gmail.com"));
        list.add(new Student("K","MAD","Karachi","k@gmail.com"));




        // Step 4: Tell RecyclerView how to arrange items (vertically)
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        recyclerView1.setLayoutManager(new LinearLayoutManager(this));

        // Step 5: Prepare data — 20 students
        students = new ArrayList<>();
        for (int i = 1; i <= 20; i++) {
            students.add("Student " + i);
        }

        // Step 6: Connect RecyclerView to Adapter (which will display our list)
        MyAdapter adapter = new MyAdapter(students);
        recyclerView.setAdapter(adapter);

        studentAdapter = new StudentAdapter(list,this);
        recyclerView1.setAdapter(studentAdapter);
    }
    void  init() {
        // Step 3: Connect our XML views with code
        recyclerView = findViewById(R.id.recyvle_view);
        list = new ArrayList<>();
        students = new ArrayList<>();
        recyclerView1 = findViewById(R.id.recyvle_view1);;
    }
}
