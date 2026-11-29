package com.example.cis183_hw02_nathangamboa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.util.ArrayList;

public class EditStudent extends AppCompatActivity
{

    EditText et_j_edit_fname;
    EditText et_j_edit_lname;
    EditText et_j_edit_username;
    EditText et_j_edit_email;
    EditText et_j_edit_age;
    EditText et_j_edit_gpa;
    Spinner spinner_j_edit_major;
    Button btn_j_editBack;
    Button btn_j_editStudent;

    ArrayAdapter<String> majorAdapter;

    DatabaseHelper db;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_edit_student);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //connect gui stuff
        et_j_edit_fname = findViewById(R.id.et_v_edit_fname);
        et_j_edit_lname = findViewById(R.id.et_v_edit_lname);
        et_j_edit_username = findViewById(R.id.et_v_edit_username);
        et_j_edit_email = findViewById(R.id.et_v_edit_email);
        et_j_edit_age = findViewById(R.id.et_v_edit_age);
        et_j_edit_gpa = findViewById(R.id.et_v_edit_gpa);
        spinner_j_edit_major = findViewById(R.id.spinner_v_edit_major);
        btn_j_editBack = findViewById(R.id.btn_v_editBack);
        btn_j_editStudent = findViewById(R.id.btn_v_editStudent);

        db = new DatabaseHelper(this);

        //fill adapter
        majorAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_item, db.fillMajors());
        majorAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item);
        //assign adpater to spinner
        spinner_j_edit_major.setAdapter(majorAdapter);

        //functions
        setOnClickListeners();
        fillEditTextsWithStudentData();
    }



    private void setOnClickListeners()
    {
        btn_j_editBack.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(EditStudent.this, MainActivity.class));
            }
        });

        btn_j_editStudent.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                Student s = new Student();

                s.setUsername(SessionData.getExistingStudent().getUsername());
                s.setFname(et_j_edit_fname.getText().toString());
                s.setLname(et_j_edit_lname.getText().toString());
                s.setEmail(et_j_edit_email.getText().toString());
                s.setAge(Integer.parseInt(et_j_edit_age.getText().toString()));
                s.setGpa(Double.parseDouble(et_j_edit_gpa.getText().toString()));
                s.setMajor(spinner_j_edit_major.getSelectedItem().toString());

                db.updateStudent(s);
                SessionData.setExistingStudent(s);
                startActivity(new Intent(EditStudent.this, MainActivity.class));
            }
        });
    }

    private void fillEditTextsWithStudentData()
    {
        et_j_edit_fname.setText(SessionData.getExistingStudent().getFname());
        et_j_edit_lname.setText(SessionData.getExistingStudent().getLname());
        et_j_edit_username.setText(SessionData.getExistingStudent().getUsername());
        //dont wanna change the username, so lock it
        et_j_edit_username.setEnabled(false);
        et_j_edit_email.setText(SessionData.getExistingStudent().getEmail());
        et_j_edit_age.setText(String.valueOf(SessionData.getExistingStudent().getAge()));
        et_j_edit_gpa.setText(String.valueOf(SessionData.getExistingStudent().getGpa()));

        //spinner stuff
        //keep spinner position so it displays their major instead of top of list
        int spinnerPosition = majorAdapter.getPosition(SessionData.getExistingStudent().getMajor());
        spinner_j_edit_major.setSelection(spinnerPosition);
    }
}