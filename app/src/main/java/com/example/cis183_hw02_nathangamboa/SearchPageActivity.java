package com.example.cis183_hw02_nathangamboa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ListView;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.lang.reflect.Array;
import java.util.ArrayList;

import javax.microedition.khronos.egl.EGLDisplay;

public class SearchPageActivity extends AppCompatActivity
{
    EditText et_j_search_name;
    EditText et_j_search_username;
    Spinner spinner_j_search_major;
    EditText et_j_search_gpaMin;
    EditText et_j_search_gpaMax;
    Button btn_j_search_back;
    Button btn_j_search_search;
    ListView lv_j_search_results;
    DatabaseHelper dbHelper;

    ArrayAdapter<String> majorAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_search_page);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //gui
        et_j_search_name = findViewById(R.id.et_v_search_name);
        et_j_search_username = findViewById(R.id.et_v_search_username);
        spinner_j_search_major = findViewById(R.id.spinner_v_search_major);
        et_j_search_gpaMin = findViewById(R.id.et_v_search_gpaMin);
        et_j_search_gpaMax = findViewById(R.id.et_v_search_gpaMax);
        btn_j_search_back = findViewById(R.id.btn_v_search_back);
        btn_j_search_search = findViewById(R.id.btn_v_search_search);
        lv_j_search_results = findViewById(R.id.lv_v_search_results);
        dbHelper = new DatabaseHelper(this);

        //fill adapter w majors
        majorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, dbHelper.fillMajors());
        majorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        spinner_j_search_major.setAdapter(majorAdapter);


        setButtonOnClickListeners();
    }

    private void setButtonOnClickListeners()
    {
        btn_j_search_back.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(SearchPageActivity.this, MainActivity.class));
            }
        });

        btn_j_search_search.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String name = et_j_search_name.getText().toString().toLowerCase();
                String username = et_j_search_username.getText().toString().toLowerCase();
                String major = spinner_j_search_major.getSelectedItem().toString();
                String minGpaString = et_j_search_gpaMin.getText().toString();
                String maxGpaString = et_j_search_gpaMax.getText().toString();

                //default to lowest
                double minGpa = 0.00;
                if(!minGpaString.isEmpty())
                {
                    //convert string to double
                    minGpa = Double.parseDouble(minGpaString);
                }
                //default to amx
                double maxGpa = 4.00;
                if(!maxGpaString.isEmpty())
                {
                    maxGpa = Double.parseDouble(maxGpaString);
                }

                ArrayList<Student> allStudents = dbHelper.getAllStudents();
                ArrayList<Student> results = new ArrayList<>();

                for(int i = 0; i < allStudents.size(); i++)
                {
                    Student s = allStudents.get(i);
                    boolean match = true;

                    if(!name.isEmpty())
                    {
                        //change to lowercase bc .contains is case sensative
                        //super mega useful bc it can work with parts of words
                        String fullName = (s.getFname() + " " + s.getLname()).toLowerCase();
                        //if full name doesnt have searched name, then it doenst match
                        if(!fullName.contains(name))
                        {
                            match = false;
                        }
                    }

                    if(!username.isEmpty())
                    {
                        if(!s.getUsername().toLowerCase().contains(username))
                        {
                            match = false;
                        }
                    }

                    if(!s.getMajor().equalsIgnoreCase(major))
                    {
                        match = false;
                    }

                    if(s.getGpa() < minGpa || s.getGpa() > maxGpa)
                    {
                        match = false;
                    }

                    if(match == true)
                    {
                        //successful match
                        results.add(s);
                    }
                }

                //create adapter and fill it w the results
                SearchAdapter resultAdapter = new SearchAdapter(SearchPageActivity.this, results);
                //assign it to the list view to show results
                lv_j_search_results.setAdapter(resultAdapter);
            }
        });
    }
}