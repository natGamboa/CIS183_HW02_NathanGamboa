package com.example.cis183_hw02_nathangamboa;

import android.content.Context;
import android.database.Cursor;
import android.database.DatabaseUtils;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import android.widget.ArrayAdapter;

import java.lang.reflect.Array;
import java.util.ArrayList;

public class DatabaseHelper extends SQLiteOpenHelper
{

    private static final String database_name = "StudentInfo.db";
    private static final String student_table_name = "Students";
    private static final String major_table_name = "Major";

    public DatabaseHelper(Context c)
    {
        super(c, database_name, null, 2);
    }

    @Override
    public void onCreate(SQLiteDatabase db)
    {
        db.execSQL("CREATE TABLE " + student_table_name + " (username varchar(50) primary key not null, fname varchar(50), lname varchar(50), email varchar(50), age int(3), gpa double, major varchar(50));");
        db.execSQL("CREATE TABLE " + major_table_name + " (majorId integer primary key autoincrement not null, majorName varchar(50), majorPrefix varchar(10));");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion)
    {
        db.execSQL("DROP TABLE IF EXISTS " + student_table_name + ";");
        db.execSQL("DROP TABLE IF EXISTS " + major_table_name + ";");

        onCreate(db);
    }

    public void addStudent(Student s)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String insertStudent = "INSERT INTO " + student_table_name + " (fname, lname, username, email, age, gpa, major) VALUES ('" + s.getFname()+ "','" + s.getLname() + "','" + s.getUsername() + "','" + s.getEmail() + "'," + s.getAge() + "," + s.getGpa() + ",'" + s.getMajor() + "');";
        //had errors bc age and gpa arent supposed to have ' '
        db.execSQL(insertStudent);
        db.close();
    }

    public void addMajor(String majorName, String majorPrefix)
    {
        SQLiteDatabase db = this.getWritableDatabase();
        String insertMajor = "INSERT INTO " + major_table_name + " (majorName, majorPrefix) VALUES ('" + majorName + "','" + majorPrefix + "');";
        db.execSQL(insertMajor);
        db.close();
    }

    public String getStudentTableName()
    {
        return student_table_name;
    }

    public String getMajorTableName()
    {
        return major_table_name;
    }

    public int countRecordsFromTable(String tableName)
    {
        SQLiteDatabase db = this.getReadableDatabase();

        int numRows = (int) DatabaseUtils.queryNumEntries(db, tableName);

        //close database whenever u open it
        db.close();

        return numRows;
    }

    public void initTables()
    {
        dummyStudentData();
        dummyMajorData();
    }

    private void dummyStudentData()
    {
        if(countRecordsFromTable(student_table_name) == 0)
        {
            SQLiteDatabase db = this.getWritableDatabase();
            db.execSQL("INSERT INTO " + student_table_name + " (fname, lname, username, email, age, gpa, major) VALUES ('Nathan', 'Gamboa', 'NGamboa', 'nathangam@yahoo.com', '18', '3.64', 'Computer Science');");

            db.close();
        }
    }

    private void dummyMajorData()
    {
        if(countRecordsFromTable(major_table_name) == 0)
        {
            SQLiteDatabase db = this.getWritableDatabase();
            db.execSQL("INSERT INTO " + major_table_name + " (majorName, majorPrefix) VALUES ('Computer Science', 'CS');");
            db.execSQL("INSERT INTO " + major_table_name + " (majorName, majorPrefix) VALUES ('Business', 'BUS');");
            db.execSQL("INSERT INTO " + major_table_name + " (majorName, majorPrefix) VALUES ('Mathematics', 'MATH');");
            db.execSQL("INSERT INTO " + major_table_name + " (majorName, majorPrefix) VALUES ('Economics', 'ECON');");
            db.execSQL("INSERT INTO " + major_table_name + " (majorName, majorPrefix) VALUES ('Biology', 'BIO');");


            db.close();
        }
    }

    public ArrayList<String> fillMajors()
    {
        ArrayList<String> majorList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectMajor ="SELECT majorName FROM " + major_table_name + ";";
        Cursor cursor = db.rawQuery(selectMajor, null);

        if(cursor.moveToFirst())
        {
            do
            {
                String majorName = cursor.getString(0);
                majorList.add(majorName);
            }
            while(cursor.moveToNext());
        }

        //close cusror before db
        cursor.close();
        db.close();

        return majorList;
    }

    public ArrayList<Student> getAllStudents()
    {
        ArrayList<Student> studentList = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();

        String selectAllStudents = "SELECT * FROM " + student_table_name + ";";
        Cursor cursor = db.rawQuery(selectAllStudents, null);

        if(cursor.moveToFirst())
        {
            do
            {
                Student s = new Student();
                s.setUsername(cursor.getString(0));
                s.setFname(cursor.getString(1));
                s.setLname(cursor.getString(2));
                s.setEmail(cursor.getString(3));
                s.setAge(cursor.getInt(4));
                s.setGpa(cursor.getDouble(5));
                s.setMajor(cursor.getString(6));

                studentList.add(s);
            }
            //loop until end of table
            while(cursor.moveToNext());
        }
        cursor.close();
        db.close();

        return studentList;
    }

    public void updateStudent(Student s)
    {
        String fn = s.getFname();
        String ln = s.getLname();
        String u = s.getUsername();
        String e = s.getEmail();
        String m = s.getMajor();
        int a = s.getAge();
        double g = s.getGpa();

        String updateCommand = "UPDATE " + student_table_name + " SET fname = '" + fn + "', lname = '" + ln + "', email = '" + e + "', age = '" + a + "', gpa = '" + g + "', major = '" + m + "' WHERE username = '" + u + "';";
        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(updateCommand);
        db.close();
    }

    public void deleteStudent(String username)
    {
        String delete = "DELETE FROM " + student_table_name + " WHERE username = '" + username + "';";

        SQLiteDatabase db = this.getWritableDatabase();
        db.execSQL(delete);
        db.close();
    }

}
