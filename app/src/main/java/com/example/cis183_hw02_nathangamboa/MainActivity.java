//===================================
//Author: Nathan Gamboa
//Date  : 11/27/2026
//Desc  : HW03, Student Info Manager
//===================================

package com.example.cis183_hw02_nathangamboa;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.AdapterView;
import android.widget.Button;
import android.widget.ListView;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity
{

    DatabaseHelper dbHelper;
    ListView lv_j_studentList;
    Button btn_j_addStudent;
    ArrayList<Student> studentList;
    StudentAdapter stuAdapter;
    Button btn_j_addMajor;
    Button btn_j_search;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_main);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //GUI
        lv_j_studentList = findViewById(R.id.lv_v_studentList);
        btn_j_addStudent = findViewById(R.id.btn_v_addStudent);
        btn_j_addMajor = findViewById(R.id.btn_v_addMajor);
        btn_j_search = findViewById(R.id.btn_v_search);

        //make new db instance
        dbHelper = new DatabaseHelper(this);
        dbHelper.initTables();

        //functions
        setButtonOnClickListeners();

        //lv stuff
        studentList = dbHelper.getAllStudents();
        stuAdapter = new StudentAdapter(this, studentList);
        lv_j_studentList.setAdapter(stuAdapter);

        setListViewClickListeners();
    }

    private void setButtonOnClickListeners()
    {
        btn_j_addStudent.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, AddStudentActivity.class));
            }
        });

        btn_j_addMajor.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, AddMajorActivity.class));
            }
        });

        btn_j_search.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(MainActivity.this, SearchPageActivity.class));
            }
        });
    }

    private void setListViewClickListeners()
    {
        lv_j_studentList.setOnItemClickListener(new AdapterView.OnItemClickListener()
        {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id)
            {
                //make student and save to session data
                Student clickedStudent = studentList.get(position);
                SessionData.setExistingStudent(clickedStudent);
                //open edit stuff to change the data
                startActivity(new Intent(MainActivity.this, EditStudent.class));
            }
        });

        lv_j_studentList.setOnItemLongClickListener(new AdapterView.OnItemLongClickListener()
        {
            @Override
            public boolean onItemLongClick(AdapterView<?> parent, View view, int position, long id)
            {
                //pass student to delete to the delete function
                //dlete student from db
                Student clickedStudent = studentList.get(position);
                dbHelper.deleteStudent(clickedStudent.getUsername());
                //delete student from list too
                studentList.remove(position);
                //refresh table stuff so the change is visible
                stuAdapter.notifyDataSetChanged();

                //fires off shrot click too if false
                //gotta be true to work
                return true;
            }
        });
    }
}