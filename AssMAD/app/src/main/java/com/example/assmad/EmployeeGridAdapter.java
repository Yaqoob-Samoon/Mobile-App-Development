package com.example.assmad;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.hrms.R;

import java.util.List;

public class EmployeeGridAdapter extends RecyclerView.Adapter<EmployeeGridAdapter.GridViewHolder> {
    private List<Employee> list;

    public EmployeeGridAdapter(List<Employee> list) { this.list = list; }

    @NonNull
    @Override
    public GridViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.grid_item_employee, parent, false);
        return new GridViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull GridViewHolder holder, int position) {
        Employee emp = list.get(position);
        holder.name.setText(emp.getFullName());
        holder.role.setText(emp.getJobTitle());
        holder.dept.setText(emp.getDepartmentName() != null ? emp.getDepartmentName() : "N/A");

        // Initials
        if(emp.getFullName() != null && !emp.getFullName().isEmpty()) {
            holder.initials.setText(emp.getFullName().substring(0, 1));
        }
    }

    @Override
    public int getItemCount() { return list.size(); }

    class GridViewHolder extends RecyclerView.ViewHolder {
        TextView name, role, dept, initials;
        public GridViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.grid_name);
            role = itemView.findViewById(R.id.grid_role);
            dept = itemView.findViewById(R.id.grid_dept);
            initials = itemView.findViewById(R.id.tv_initials);
        }
    }
}