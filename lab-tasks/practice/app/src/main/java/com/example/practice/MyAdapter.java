package com.example.practice;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class MyAdapter  extends RecyclerView.Adapter<MyAdapter.ViewHolder> {

    private  List<String> studentList;
    private Context context;


    public MyAdapter(List<String> studentList) {
        this.studentList = studentList;
    }

    @NonNull
    @Override
    public MyAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.list_item,parent,false);

        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MyAdapter.ViewHolder holder, int position) {
        holder.studentName.setText(studentList.get(position));
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }


    static class ViewHolder extends RecyclerView.ViewHolder {
    TextView studentName;

    public ViewHolder(@NonNull View itemView ){
        super(itemView);
        studentName = itemView.findViewById(R.id.student_name);
    }
}


}
