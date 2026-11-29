package com.example.cis183_hw02_nathangamboa;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class StudentAdapter extends BaseAdapter
{
    Context context;
    ArrayList<Student> studentList;
    LayoutInflater inflater;

    public StudentAdapter(Context c, ArrayList<Student> students)
    {
        context = c;
        studentList = students;
    }

    @Override
    public int getCount()
    {
        return studentList.size();
    }

    @Override
    public Object getItem(int i)
    {
        return studentList.get(i);
    }

    @Override
    public long getItemId(int i)
    {
        return i;
    }

    @Override
    public View getView(int i, View view, ViewGroup viewgroup)
    {
        if(view == null)
        {
            LayoutInflater mInflater = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            view = mInflater.inflate(R.layout.student_cell, null);
        }

        //gui
        TextView fname = view.findViewById(R.id.tv_v_fname);
        TextView lname = view.findViewById(R.id.tv_v_lname);
        TextView username = view.findViewById(R.id.tv_v_username);
        TextView email = view.findViewById(R.id.tv_v_email);
        TextView age = view.findViewById(R.id.tv_v_age);
        TextView gpa = view.findViewById(R.id.tv_v_gpa);
        TextView major = view.findViewById(R.id.tv_v_major);

        Student s = studentList.get(i);

        fname.setText("First name: " + s.getFname());
        lname.setText("Last name: " + s.getLname());
        username.setText("Username: " + s.getUsername());
        email.setText("Email: " + s.getEmail());
        major.setText("Major: " + s.getMajor());
        //have to different bc theyre int/doubel
        age.setText("Age: " + String.valueOf(s.getAge()));
        gpa.setText("GPA: " + String.valueOf(s.getGpa()));

        return view;
    }
}
