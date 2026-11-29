package com.example.cis183_hw02_nathangamboa;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import android.widget.TextView;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class SearchAdapter extends BaseAdapter
{
    Context context;
    ArrayList<Student> studentList;
    LayoutInflater inflater;

    public SearchAdapter(Context c, ArrayList<Student> students)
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
    public View getView(int i, View view, ViewGroup viewGroup)
    {
        if(view == null)
        {
            LayoutInflater mInflater = (LayoutInflater) context.getSystemService(MainActivity.LAYOUT_INFLATER_SERVICE);
            view = mInflater.inflate(R.layout.search_cell, null);
        }

        //gui
        TextView fname = view.findViewById(R.id.tv_v_searchCell_fname);
        TextView lname = view.findViewById(R.id.tv_v_searchCell_lname);
        TextView username = view.findViewById(R.id.tv_v_searchCell_username);
        TextView email = view.findViewById(R.id.tv_v_searchCell_email);
        TextView major = view.findViewById(R.id.tv_v_searchCell_major);
        TextView age = view.findViewById(R.id.tv_v_searchCell_age);
        TextView gpa = view.findViewById(R.id.tv_v_searchCell_gpa);

        Student s = studentList.get(i);

        fname.setText("First name: " + s.getFname());
        lname.setText("Last name: " + s.getLname());
        username.setText("Username: " + s.getUsername());
        email.setText("Email: " + s.getEmail());
        major.setText("Major: " + s.getMajor());
        age.setText("Age: " + String.valueOf(s.getAge()));
        gpa.setText("GPA: " + String.valueOf(s.getGpa()));

        return view;
    }
}
