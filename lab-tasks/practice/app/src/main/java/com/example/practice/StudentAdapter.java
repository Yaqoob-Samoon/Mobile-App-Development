package com.example.practice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.viewHolder> {

    private List<Student> studentList;
    private Context context;

    public StudentAdapter(List<Student> studentList, Context context) {
        this.studentList = studentList;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.student_layout,parent,false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        holder.name.setText(studentList.get(position).getName());
        holder.address.setText(studentList.get(position).getAddress());
        holder.email.setText(studentList.get(position).getEmail());
        holder.subject.setText(studentList.get(position).getSubject());
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder{

        TextView name,email,address,subject;
        public viewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.stdname);
            address = itemView.findViewById(R.id.stdaddress);
            subject = itemView.findViewById(R.id.stdsubject);
            email = itemView.findViewById(R.id.stdemail);
        }
    }
}