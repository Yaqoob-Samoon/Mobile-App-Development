package com.example.asssignment;

import android.content.Context;
import android.net.Uri;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;
import java.util.Locale;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private Context context;
    private List<StudentModel> studentList;

    public StudentAdapter(Context context, List<StudentModel> studentList) {
        this.context = context;
        this.studentList = studentList;
    }

    @NonNull
    @Override
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Inflate the card layout
        View view = LayoutInflater.from(context).inflate(R.layout.item_student_card, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        StudentModel student = studentList.get(position);

        // Set top-level info
        holder.tvName.setText(student.getName());
        holder.tvDepartment.setText(student.getDepartment());

        // Set image
        if (student.getImageUriString() != null && !student.getImageUriString().isEmpty()) {
            holder.ivStudentPic.setImageURI(Uri.parse(student.getImageUriString()));
        } else {
            // Placeholder
            holder.ivStudentPic.setImageResource(android.R.drawable.ic_menu_camera);
        }

        // Set subject data
        List<StudentModel.Subject> subjects = student.getSubjects();
        if (subjects.size() >= 6) {
            bindSubjectRow(holder.sub1Row, subjects.get(0));
            bindSubjectRow(holder.sub2Row, subjects.get(1));
            bindSubjectRow(holder.sub3Row, subjects.get(2));
            bindSubjectRow(holder.sub4Row, subjects.get(3));
            bindSubjectRow(holder.sub5Row, subjects.get(4));
            bindSubjectRow(holder.sub6Row, subjects.get(5));
        }

        // Set totals
        holder.tvTotalObtained.setText(String.valueOf(student.getTotalObtained()));
        holder.tvPercentage.setText(String.format(Locale.US, "%.2f%%", student.getPercentage()));
    }

    private void bindSubjectRow(View rowView, StudentModel.Subject subject) {
        TextView name = rowView.findViewById(R.id.row_tvSubjectName);
        TextView total = rowView.findViewById(R.id.row_tvTotalMarks);
        TextView obtained = rowView.findViewById(R.id.row_tvObtainedMarks);
        TextView percent = rowView.findViewById(R.id.row_tvPercent);

        name.setText(subject.getName());
        total.setText(String.valueOf(subject.getTotalMarks()));
        obtained.setText(String.valueOf(subject.getObtainedMarks()));
        percent.setText(String.format(Locale.US, "%.0f%%", subject.getPercentage()));
    }


    @Override
    public int getItemCount() {
        return studentList.size();
    }

    // --- ViewHolder Class ---
    public static class StudentViewHolder extends RecyclerView.ViewHolder {

        ImageView ivStudentPic;
        TextView tvName, tvDepartment;
        TextView tvTotalObtained, tvPercentage;

        // Views for the 6 subject rows
        View sub1Row, sub2Row, sub3Row, sub4Row, sub5Row, sub6Row;

        public StudentViewHolder(@NonNull View itemView) {
            super(itemView);

            ivStudentPic = itemView.findViewById(R.id.card_ivStudentPic);
            tvName = itemView.findViewById(R.id.card_tvName);
            tvDepartment = itemView.findViewById(R.id.card_tvDepartment);

            // Find the 6 included layouts
            sub1Row = itemView.findViewById(R.id.sub1_row);
            sub2Row = itemView.findViewById(R.id.sub2_row);
            sub3Row = itemView.findViewById(R.id.sub3_row);
            sub4Row = itemView.findViewById(R.id.sub4_row);
            sub5Row = itemView.findViewById(R.id.sub5_row);
            sub6Row = itemView.findViewById(R.id.sub6_row);

            tvTotalObtained = itemView.findViewById(R.id.card_tvTotalObtained);
            tvPercentage = itemView.findViewById(R.id.card_tvPercentage);
        }
    }
}