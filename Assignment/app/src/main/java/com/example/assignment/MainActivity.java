package com.example.assignment;


import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView, recyclerView1;
    private List<String> list;
    private List<Student> students;
    private MyAdapter adapter;
    private ReportCardAdapter reportCardAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        init();

        // ----------------------------------------------------
        // ADDED MORE DIVERSE STUDENT DATA HERE
        // Structure: Name, Department, Sub1_MAD_Marks, Sub2_Database_Marks, Sub3_English_Marks
        // ----------------------------------------------------
        students.add(new Student("Ahmad Khan","CS", 85, 78, 91));
        students.add(new Student("Bina Tariq","IT", 92, 88, 75));
        students.add(new Student("Caleb John","SE", 65, 80, 70));
        students.add(new Student("Dania Ali","CS", 77, 95, 83));
        students.add(new Student("Eman Farooq","IT", 81, 72, 90));
        students.add(new Student("Faisal Ghafoor","SE", 90, 85, 76));
        students.add(new Student("Gia Hayes","CS", 70, 68, 81));
        students.add(new Student("Hamza Ijaz","IT", 95, 99, 93));
        students.add(new Student("Iqra Javed","SE", 62, 75, 68));
        students.add(new Student("Kiran Lodi","CS", 88, 80, 85));
        students.add(new Student("Muzammil Nasir","IT", 73, 65, 79));
        students.add(new Student("Nida Omar","SE", 55, 60, 58));
        students.add(new Student("Peter Quinn","CS", 89, 91, 87));


        // 1. Setup for simple string list (recyclerView)
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        for(int i=1;i<=2000;i++)
        {
            list.add("Simple Item "+i);
        }

        adapter = new MyAdapter(list,this);
        recyclerView.setAdapter(adapter);

        // 2. Setup for complex Report Card list (recyclerView1)
        recyclerView1.setLayoutManager(new LinearLayoutManager(this));
        reportCardAdapter = new ReportCardAdapter(students,this);
        recyclerView1.setAdapter(reportCardAdapter);
    }

    void init()
    {
        recyclerView = findViewById(R.id.recyvle_view);
        list = new ArrayList<>();
        students = new ArrayList<>();
        recyclerView1 = findViewById(R.id.recyvle_view1);
    }
}