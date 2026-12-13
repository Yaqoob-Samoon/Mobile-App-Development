// File: StudentCardAdapter.java
package com.example.student_card;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.core.content.ContextCompat;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class StudentCardAdapter extends RecyclerView.Adapter<StudentCardAdapter.StudentViewHolder> {

    private List<Student> studentList;
    private OnItemLongClickListener longClickListener;
    private Context context; // We need context to inflate views

    // Interface for long click
    public interface OnItemLongClickListener {
        void onItemLongClick(int position);
    }

    public void setOnItemLongClickListener(OnItemLongClickListener listener) {
        this.longClickListener = listener;
    }

    // Constructor
    public StudentCardAdapter(List<Student> studentList) {
        this.studentList = studentList;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Save context from parent
        this.context = parent.getContext();
        View view = LayoutInflater.from(context).inflate(R.layout.card_student, parent, false);
        return new StudentViewHolder(view, longClickListener);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);

        // 1. Bind Header Info
        holder.tvName.setText(student.getName());
        holder.tvDepartment.setText(student.getDepartment());

        // Load image
        Uri photoUri = Uri.parse(student.getPhotoUriString());
        try {
            holder.imgStdPic.setImageURI(photoUri);
        } catch (Exception e) {
            // Fallback if URI is invalid
            holder.imgStdPic.setImageResource(R.drawable.ic_launcher_foreground);
        }

        // 2. Clear the marks container (for recycling)
        holder.llMarksRowsContainer.removeAllViews();

        // 3. Populate the marks table dynamically
        List<SubjectPerformance> performances = student.getPerformances();
        LayoutInflater inflater = LayoutInflater.from(context);

        for (SubjectPerformance perf : performances) {
            // Inflate the new row layout
            View rowView = inflater.inflate(R.layout.item_performance_row, holder.llMarksRowsContainer, false);

            // Find views in the new row
            TextView tvSubject = rowView.findViewById(R.id.tv_subject_row);
            TextView tvTotal = rowView.findViewById(R.id.tv_total_marks_row);
            TextView tvObtained = rowView.findViewById(R.id.tv_obtained_marks_row);
            TextView tvPercentage = rowView.findViewById(R.id.tv_percentage_row);

            // Set data for the row
            tvSubject.setText(perf.getSubjectName());
            tvTotal.setText(String.valueOf(perf.getTotalMarks()));
            tvObtained.setText(String.valueOf(perf.getObtainedMarks()));
            tvPercentage.setText(String.format(Locale.getDefault(), "%.1f%%", perf.getPercentage()));

            // Set color for obtained marks based on percentage
            if (perf.getPercentage() < 40) {
                tvObtained.setTextColor(ContextCompat.getColor(context, R.color.danger_red)); // You'll need to define this color
            } else {
                tvObtained.setTextColor(ContextCompat.getColor(context, R.color.success_green));
            }

            // Add the new row to the container
            holder.llMarksRowsContainer.addView(rowView);
        }

        // 4. Bind Overall Performance
        double overallPercentage = student.getOverallPercentage();
        String status = student.getPerformanceStatus();

        String overallText = String.format(Locale.getDefault(), "Overall: %.1f%% (%d/%d)",
                overallPercentage,
                student.getOverallObtainedMarks(),
                student.getOverallTotalMarks()
        );
        holder.tvOverallPercentage.setText(overallText);
        holder.tvPerformanceStatus.setText(status);

        // 5. Set status pill color
        int statusColor;
        int statusBgRes;

        if (status.equals("Excellent") || status.equals("Good")) {
            statusColor = ContextCompat.getColor(context, R.color.success_green);
            statusBgRes = R.drawable.status_background; // Assuming this is green-ish
        } else if (status.equals("Average")) {
            statusColor = ContextCompat.getColor(context, R.color.warning_yellow); // Define this color
            statusBgRes = R.drawable.status_background_success; // You need to create this drawable
        } else { // Poor
            statusColor = ContextCompat.getColor(context, R.color.danger_red); // Define this color
            statusBgRes = R.drawable.status_background_success; // You need to create this drawable
        }

        holder.tvPerformanceStatus.setTextColor(statusColor);
        // Assuming you have different drawables for different statuses:
        // holder.tvPerformanceStatus.setBackgroundResource(statusBgRes);
        // If not, the default one is fine, just the text color will change.

    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    // Method to delete item
    public void deleteItem(int position) {
        studentList.remove(position);
        notifyItemRemoved(position);
        notifyItemRangeChanged(position, studentList.size());
    }

    // ViewHolder Class
    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        // Header
        ImageView imgStdPic;
        TextView tvName, tvDepartment;

        // Performance Table
        LinearLayout llMarksRowsContainer; // The container for our rows

        // Performance Summary
        TextView tvOverallPercentage, tvPerformanceStatus;

        public StudentViewHolder(@NonNull View itemView, final OnItemLongClickListener listener) {
            super(itemView);
            // Header
            imgStdPic = itemView.findViewById(R.id.img_std_pic);
            tvName = itemView.findViewById(R.id.tv_name);
            tvDepartment = itemView.findViewById(R.id.tv_department);

            // Table
            llMarksRowsContainer = itemView.findViewById(R.id.ll_marks_rows_container);

            // Summary
            tvOverallPercentage = itemView.findViewById(R.id.tv_overall_percentage);
            tvPerformanceStatus = itemView.findViewById(R.id.tv_performance_status);

            // Setup long click listener
            itemView.setOnLongClickListener(v -> {
                if (listener != null) {
                    int position = getAdapterPosition();
                    if (position != RecyclerView.NO_POSITION) {
                        listener.onItemLongClick(position);
                        return true;
                    }
                }
                return false;
            });
        }
    }
}