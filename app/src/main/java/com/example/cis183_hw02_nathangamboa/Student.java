package com.example.cis183_hw02_nathangamboa;

public class Student
{
    String fname;
    String lname;
    String username;
    String email;
    int age;
    double gpa;
    String major;

    //constructor
    public Student()
    {
        //empty one lowk useless
    }

    public Student(String f, String l, String user, String em, int a, double g, String mj)
    {
        fname = f;
        lname = l;
        username = user;
        email = em;
        age = a;
        gpa = g;
        major = mj;
    }

    public String getFname()
    {
        return fname;
    }

    public void setFname(String fname)
    {
        this.fname = fname;
    }

    public String getLname()
    {
        return lname;
    }

    public void setLname(String lname)
    {
        this.lname = lname;
    }

    public String getUsername()
    {
        return username;
    }

    public void setUsername(String username)
    {
        this.username = username;
    }

    public String getEmail()
    {
        return email;
    }

    public void setEmail(String email)
    {
        this.email = email;
    }

    public int getAge()
    {
        return age;
    }

    public void setAge(int age)
    {
        this.age = age;
    }

    public double getGpa()
    {
        return gpa;
    }

    public void setGpa(double gpa)
    {
        this.gpa = gpa;
    }

    public String getMajor()
    {
        return major;
    }

    public void setMajor(String major)
    {
        this.major = major;
    }
}
