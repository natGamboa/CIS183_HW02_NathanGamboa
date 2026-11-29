package com.example.cis183_hw02_nathangamboa;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import org.w3c.dom.Text;

import java.util.ArrayList;

public class AddMajorActivity extends AppCompatActivity
{

    EditText et_j_majorName;
    EditText et_j_majorAbb;
    TextView tv_v_error;
    Button btn_j_majorBack;
    Button btn_j_createMajor;
    DatabaseHelper dbHelper;

    @SuppressLint("MissingInflatedId")
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        EdgeToEdge.enable(this);
        setContentView(R.layout.activity_add_major);
        ViewCompat.setOnApplyWindowInsetsListener(findViewById(R.id.main), (v, insets) -> {
            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());
            v.setPadding(systemBars.left, systemBars.top, systemBars.right, systemBars.bottom);
            return insets;
        });

        //gui
        et_j_majorName = findViewById(R.id.et_v_majorName);
        et_j_majorAbb = findViewById(R.id.et_v_majorAbb);
        tv_v_error = findViewById(R.id.tv_v_error);
        btn_j_majorBack = findViewById(R.id.btn_v_majorBack);
        btn_j_createMajor = findViewById(R.id.btn_v_createMajor);
        dbHelper = new DatabaseHelper(this);
        tv_v_error.setVisibility(View.INVISIBLE);

        setButtonOnClickListeners();
    }

    private void setButtonOnClickListeners()
    {
        btn_j_majorBack.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                startActivity(new Intent(AddMajorActivity.this, MainActivity.class));
            }
        });

        btn_j_createMajor.setOnClickListener(new View.OnClickListener()
        {
            @Override
            public void onClick(View v)
            {
                String majorName = et_j_majorName.getText().toString();
                String majorAbb = et_j_majorAbb.getText().toString();

                if(!majorName.isEmpty() && !majorAbb.isEmpty())
                {
                    ArrayList<String> existingMajors = dbHelper.fillMajors();
                    boolean exists = false;

                    for(int i = 0; i < existingMajors.size(); i++)
                    {
                        //test to make sure the major doesnt already exist
                        //caps dont matter
                        if(existingMajors.get(i).equalsIgnoreCase(majorName))
                        {
                            exists = true;
                        }
                    }

                    if(exists == true)
                    {
                        tv_v_error.setText("ERROR: Major Already Exists");
                        tv_v_error.setVisibility(View.VISIBLE);
                    }
                    else
                    {
                        tv_v_error.setVisibility(View.INVISIBLE);
                        dbHelper.addMajor(majorName, majorAbb);
                        startActivity(new Intent(AddMajorActivity.this, MainActivity.class));
                    }
                }
                else
                {
                    tv_v_error.setText("Fill out all fields");
                    tv_v_error.setVisibility(View.VISIBLE);
                }
            }
        });
    }
}