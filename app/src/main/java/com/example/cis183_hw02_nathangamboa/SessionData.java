package com.example.cis183_hw02_nathangamboa;

public class SessionData
{
    private static Student existingStudent;

    public static Student getExistingStudent()
    {
        return existingStudent;
    }

    public static void setExistingStudent(Student existingStudent)
    {
        SessionData.existingStudent = existingStudent;
    }
}
