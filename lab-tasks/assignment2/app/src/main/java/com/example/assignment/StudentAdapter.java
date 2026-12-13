package com.example.assignment;

import android.content.Context;
import android.net.Uri;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.Locale;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    Context context;
    ArrayList<Student> studentList;

    public StudentAdapter(Context context, ArrayList<Student> studentList) {
        this.context = context;
        this.studentList = studentList;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.student_card_item, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student student = studentList.get(position);

        // 1. Set main info
        holder.tvStudentName.setText(student.getName());
        holder.tvDepartment.setText(student.getDepartment());

        // 2. Set Image
        if (student.getImageUri() != null) {
            holder.ivStudentPic.setImageURI(Uri.parse(student.getImageUri()));
        } else {
            // Fallback if no image
            holder.ivStudentPic.setImageResource(android.R.drawable.ic_dialog_info);
        }

        // 3. Dynamically populate the subjects table
        // Clear all views except the header row (index 0)
        int childCount = holder.tableSubjects.getChildCount();
        if (childCount > 1) {
            holder.tableSubjects.removeViews(1, childCount - 1);
        }

        for (Subject subject : student.getSubjects()) {
            TableRow tr = new TableRow(context);
            tr.setLayoutParams(new TableRow.LayoutParams(TableRow.LayoutParams.MATCH_PARENT, TableRow.LayoutParams.WRAP_CONTENT));
            tr.setPadding(4, 4, 4, 4);

            TextView tvSubject = createTableCell(subject.getSubjectName(), 1f, Gravity.START);
            TextView tvTotal = createTableCell(String.valueOf(subject.getTotalMarks()), 0f, Gravity.CENTER);
            TextView tvObtained = createTableCell(String.valueOf(subject.getObtainedMarks()), 0f, Gravity.CENTER);

            // Calculate subject percentage
            double subPerc = (subject.getTotalMarks() == 0) ? 0 :
                    ((double) subject.getObtainedMarks() / subject.getTotalMarks()) * 100.0;
            String percString = String.format(Locale.US, "%.1f", subPerc);
            TextView tvPerc = createTableCell(percString, 0f, Gravity.CENTER);

            tr.addView(tvSubject);
            tr.addView(tvTotal);
            tr.addView(tvObtained);
            tr.addView(tvPerc);

            holder.tableSubjects.addView(tr);
        }

        // 4. Set final results
        String totalString = String.format(Locale.US, "Total: %d / %d",
                student.getTotalObtainedMarks(), student.getTotalMarks());
        holder.tvTotalResult.setText(totalString);

        String percString = String.format(Locale.US, "Percentage: %.1f%%", student.getPercentage());
        holder.tvPercentageResult.setText(percString);
    }

    // Helper method to create TextViews for the table cells
    private TextView createTableCell(String text, float weight, int gravity) {
        TextView tv = new TextView(context);
        TableRow.LayoutParams params;
        if (weight > 0) {
            params = new TableRow.LayoutParams(0, TableRow.LayoutParams.WRAP_CONTENT, weight);
        } else {
            params = new TableRow.LayoutParams(TableRow.LayoutParams.WRAP_CONTENT, TableRow.LayoutParams.WRAP_CONTENT);
        }
        params.setMargins(4,4,4,4);
        tv.setLayoutParams(params);
        tv.setText(text);
        tv.setGravity(gravity);
        tv.setPadding(4, 4, 4, 4);
        return tv;
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }


    // --- ViewHolder Class ---
    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        ImageView ivStudentPic;
        TextView tvStudentName, tvDepartment;
        TableLayout tableSubjects;
        TextView tvTotalResult, tvPercentageResult;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);
            ivStudentPic = itemView.findViewById(R.id.ivStudentPic);
            tvStudentName = itemView.findViewById(R.id.tvStudentName);
            tvDepartment = itemView.findViewById(R.id.tvDepartment);
            tableSubjects = itemView.findViewById(R.id.tableSubjects);
            tvTotalResult = itemView.findViewById(R.id.tvTotalResult);
            tvPercentageResult = itemView.findViewById(R.id.tvPercentageResult);
        }
    }
}