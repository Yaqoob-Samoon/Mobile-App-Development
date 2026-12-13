package com.example.studentresultcards; // Replace with your actual package name

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TableLayout;
import android.widget.TableRow;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StudentAdapter extends RecyclerView.Adapter<StudentAdapter.StudentViewHolder> {

    private List<Student> studentList;
    private Context context;

    public StudentAdapter(Context context, List<Student> studentList) {
        this.context = context;
        this.studentList = studentList;
    }

    @NonNull
    @Override
    // Inflates the custom layout (R.layout.card_item) for a single card
    public StudentViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.card_item, parent, false);
        return new StudentViewHolder(view);
    }

    @Override
    // Binds the data from the Student object to the views in the CardView
    public void onBindViewHolder(@NonNull StudentViewHolder holder, int position) {
        Student currentStudent = studentList.get(position);

        holder.nameTextView.setText(currentStudent.getName());
        holder.departmentTextView.setText(currentStudent.getDepartment());

        // Load image (using its URI)
        if (currentStudent.getPictureUri() != null) {
            holder.stdPicImageView.setImageURI(currentStudent.getPictureUri());
        } else {
            // Placeholder if no image is selected
            holder.stdPicImageView.setImageResource(R.drawable.ic_placeholder);
        }

        // Dynamically populate the TableLayout
        holder.marksTableLayout.removeAllViews(); // Clear previous data

        // Add header row (optional, but good practice)
        // Note: For simplicity and to match the image, we'll only populate the data rows.
        // The card_item.xml already provides basic structure.

        String[] subjects = currentStudent.getSubjects();
        String[] totals = currentStudent.getTotals();
        String[] obtains = currentStudent.getObtains();
        String[] percentages = currentStudent.getPercentages();

        // Assuming all arrays have the same length (e.g., 6 subjects)
        for (int i = 0; i < subjects.length; i++) {
            TableRow row = new TableRow(context);

            // Add Subject TextView
            TextView subjectTV = new TextView(context);
            subjectTV.setText(subjects[i]);
            row.addView(subjectTV);

            // Add Total TextView
            TextView totalTV = new TextView(context);
            totalTV.setText(totals[i]);
            row.addView(totalTV);

            // Add Obtain TextView
            TextView obtainTV = new TextView(context);
            obtainTV.setText(obtains[i]);
            row.addView(obtainTV);

            // Add Percentage TextView
            TextView percentTV = new TextView(context);
            percentTV.setText(percentages[i]);
            row.addView(percentTV);

            holder.marksTableLayout.addView(row);
        }
    }

    @Override
    public int getItemCount() {
        return studentList.size();
    }

    // ViewHolder class to hold the view references
    public static class StudentViewHolder extends RecyclerView.ViewHolder {
        public ImageView stdPicImageView;
        public TextView nameTextView;
        public TextView departmentTextView;
        public TableLayout marksTableLayout;

        public StudentViewHolder(View itemView) {
            super(itemView);
            // Link to the views in the custom layout (card_item.xml)
            stdPicImageView = itemView.findViewById(R.id.std_pic_image_view);
            nameTextView = itemView.findViewById(R.id.name_text_view);
            departmentTextView = itemView.findViewById(R.id.department_text_view);
            marksTableLayout = itemView.findViewById(R.id.marks_table_layout);
        }
    }
}