package com.example.asss3; // <--- FIXED PACKAGE NAME

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class BusinessCardAdapter extends RecyclerView.Adapter<BusinessCardAdapter.CardViewHolder> {

    private List<Employee> list;

    public BusinessCardAdapter(List<Employee> list) {
        this.list = list;
    }

    @NonNull
    @Override
    public CardViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_business_card, parent, false);
        return new CardViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CardViewHolder holder, int position) {
        Employee emp = list.get(position);
        holder.tvName.setText(emp.getFullName());
        holder.tvJob.setText(emp.getJobTitle());
        holder.tvDept.setText(emp.getDepartmentName());
        holder.tvEmail.setText(emp.getEmail());
        holder.tvId.setText("ID: " + emp.getEmployeeId());
    }

    @Override
    public int getItemCount() { return list.size(); }

    class CardViewHolder extends RecyclerView.ViewHolder {
        TextView tvName, tvJob, tvDept, tvEmail, tvId;
        public CardViewHolder(@NonNull View itemView) {
            super(itemView);
            tvName = itemView.findViewById(R.id.card_name);
            tvJob = itemView.findViewById(R.id.card_job);
            tvDept = itemView.findViewById(R.id.card_dept);
            tvEmail = itemView.findViewById(R.id.card_email);
            tvId = itemView.findViewById(R.id.card_id);
        }
    }
}