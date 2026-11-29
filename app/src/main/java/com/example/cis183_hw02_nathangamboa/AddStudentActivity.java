package com.example.cis183_hw02_nathangamboa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class AddStudentActivity extends AppCompatActivity
{

    EditText et_j_fname;
    EditText et_j_lname;
    EditText et_j_username;
    EditText et_j_email;
    EditText et_j_age;
    EditText et_j_gpa;
    Spinner spinner_j_major;
    Button btn_j_addStuBack;
    Button btn_j_createStudent;
    TextView tv_j_addStu_error;

    DatabaseHelper dbHelper;
    ArrayAdapter<String> majorAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //gui
        et_j_fname = findViewById(R.id.et_v_fname);
        et_j_lname = findViewById(R.id.et_v_lname);
        et_j_username = findViewById(R.id.et_v_username);
        et_j_email = findViewById(R.id.et_v_email);
        et_j_age = findViewById(R.id.et_v_age);
        et_j_gpa = findViewById(R.id.et_v_gpa);
        spinner_j_major = findViewById(R.id.spinner_v_major);
        btn_j_addStuBack = findViewById(R.id.btn_v_addStuBack);
        btn_j_createStudent = findViewById(R.id.btn_v_createStudent);
        tv_j_addStu_error = findViewById(R.id.tv_v_addStu_error);
        tv_j_addStu_error.setVisibility(View.INVISIBLE);
        dbHelper = new DatabaseHelper(this);

        //fill adapter
        majorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, dbHelper.fillMajors());
        majorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //assign adpater to spinner
        spinner_j_major.setAdapter(majorAdapter);

        //functions
        setOnClickListeners();
    }


    private void setOnClickListeners()
    {
        btn_j_addStuBack.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(AddStudentActivity.this, MainActivity.class));
            }
        });

        btn_j_createStudent.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String fname = et_j_fname.getText().toString();
                String lname = et_j_lname.getText().toString();
                String username = et_j_username.getText().toString();
                String email = et_j_email.getText().toString();
                String ageString = et_j_age.getText().toString();
                String gpaString = et_j_gpa.getText().toString();


                String major = spinner_j_major.getSelectedItem().toString();

                if(!fname.isEmpty() && !lname.isEmpty() && !username.isEmpty() && !email.isEmpty() && !ageString.isEmpty() && !gpaString.isEmpty())
                {
                    ArrayList<Student> studentList = dbHelper.getAllStudents();
                    boolean userExists = false;

                    for(int i = 0; i < studentList.size(); i++)
                    {
                        if(studentList.get(i).getUsername().equalsIgnoreCase(username))
                        {
                            userExists = true;
                        }
                    }

                    if(userExists == true)
                    {
                        tv_j_addStu_error.setText("ERROR: Username already exists");
                        tv_j_addStu_error.setVisibility(View.VISIBLE);
                    }
                    else
                    {
                        tv_j_addStu_error.setVisibility(View.INVISIBLE);

                        //convert stuff to respective variable values
                        int age = Integer.parseInt(ageString);
                        double gpa = Double.parseDouble(gpaString);

                        Student s = new Student();
                        s.setFname(fname);
                        s.setLname(lname);
                        s.setUsername(username);
                        s.setEmail(email);
                        s.setAge(age);
                        s.setGpa(gpa);
                        s.setMajor(major);

                        dbHelper.addStudent(s);

                        startActivity(new Intent(AddStudentActivity.this, MainActivity.class));
                    }

                }
                else
                {
                 tv_j_addStu_error.setText("Fill out all fields");
                 tv_j_addStu_error.setVisibility(View.VISIBLE);
                }
            }
        });
    }
}