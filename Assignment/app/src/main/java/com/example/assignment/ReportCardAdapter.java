package com.example.assignment;


import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;

public class ReportCardAdapter extends RecyclerView.Adapter<ReportCardAdapter.viewHolder> {

    private List<Student> studentList;
    private Context context;

    public ReportCardAdapter(List<Student> studentList, Context context) {
        this.studentList = studentList;
        this.context = context;
    }

    @NonNull
    @Override
    public viewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.report_card_layout, parent, false);
        return new viewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull viewHolder holder, int position) {
        Student student = studentList.get(position);

        // Set Name and Department
        holder.name.setText(student.getName());
        holder.department.setText(student.getDepartment());

        // Populate Table Rows
        // Subject 1
        int s1_obtain = student.getSubject1_Obtain();
        holder.sub1_obtain.setText(String.valueOf(s1_obtain));
        holder.sub1_perc.setText(student.getPercentage(s1_obtain));

        // Subject 2
        int s2_obtain = student.getSubject2_Obtain();
        holder.sub2_obtain.setText(String.valueOf(s2_obtain));
        holder.sub2_perc.setText(student.getPercentage(s2_obtain));

        // Subject 3
        int s3_obtain = student.getSubject3_Obtain();
        holder.sub3_obtain.setText(String.valueOf(s3_obtain));
        holder.sub3_perc.setText(student.getPercentage(s3_obtain));
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    public class viewHolder extends RecyclerView.ViewHolder {

        TextView name, department;
        TextView sub1_obtain, sub1_perc;
        TextView sub2_obtain, sub2_perc;
        TextView sub3_obtain, sub3_perc;

        public viewHolder(@NonNull View itemView) {
            super(itemView);
            // Top Section mapping
            name = itemView.findViewById(R.id.report_name);
            department = itemView.findViewById(R.id.report_department);

            // Table Row 1 mapping
            sub1_obtain = itemView.findViewById(R.id.subject_1_obtain);
            sub1_perc = itemView.findViewById(R.id.subject_1_perc);

            // Table Row 2 mapping
            sub2_obtain = itemView.findViewById(R.id.subject_2_obtain);
            sub2_perc = itemView.findViewById(R.id.subject_2_perc);

            // Table Row 3 mapping
            sub3_obtain = itemView.findViewById(R.id.subject_3_obtain);
            sub3_perc = itemView.findViewById(R.id.subject_3_perc);
        }
    }
}