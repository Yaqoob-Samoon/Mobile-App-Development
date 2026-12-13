package com.example.class_work;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class StudentAdapter extends BaseAdapter {

    private Context context;
    private List<Student> students;


    public StudentAdapter(Context context, List<Student> students) {
        this.context = context;
        this.students = students;
    }

    @Override
    public int getCount() {
        return students.size();
    }

    @Override
    public Object getItem(int position) {
        return students.get(position);
    }

    @Override
    public long getItemId(int position) {
        return position;
    }

    @Override
    public View getView(int position, View convertView, ViewGroup parent) {
        viewHolder viewHolder;
        if(convertView==null)
        {
            convertView = LayoutInflater.from(context).inflate(R.layout.student_layout,parent,false);
            viewHolder = new viewHolder(convertView);
            convertView.setTag(viewHolder);
        }
        else{
            viewHolder = (viewHolder) convertView.getTag();
        }
        Student s = students.get(position);
        viewHolder.name.setText(s.getName());
        viewHolder.city.setText(s.getCity());
        viewHolder.gender.setText(s.getGender());

        return convertView;
    }
    private class viewHolder {
        TextView name,city,gender;
        public viewHolder(View view) {
            name = view.findViewById(R.id.text_name);
            city = view.findViewById(R.id.text_city);
            gender = view.findViewById(R.id.text_gender);
        }
    }
}