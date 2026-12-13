package com.example.assmad;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hrms.R;

import java.util.List;

public class EmployeeAdapter extends RecyclerView.Adapter<EmployeeAdapter.viewHolder> {

    private List<Employee> employeeList;

    public EmployeeAdapter(List<Employee> employeeList) {
        this.employeeList = employeeList;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.employee_layout, parent, false);
        return new viewHolder(view);
    }

    @Nullable
    public int getItem(int position) {
        return position;
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        Employee employee = employeeList.get(position);
        holder.name.setText(employee.getFullName());
        holder.title.setText(employee.getJobTitle());
    }

    @Override
    public int getItemCount() {
        return employeeList.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder {
        TextView name, title;

        public viewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.name);
            title = itemView.findViewById(R.id.title);
        }
    }
}