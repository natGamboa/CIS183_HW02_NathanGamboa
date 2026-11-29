package com.example.cis183_hw02_nathangamboa;

public class Major
{
    int majorId;
    String majorName;
    String majorPrefix;

    //constructor
    public Major()
    {
        //blank
    }

    public Major(int mi, String mn, String mp)
    {
        majorId = mi;
        majorName = mn;
        majorPrefix = mp;
    }

    public int getMajorId()
    {
        return majorId;
    }

    public void setMajorId(int majorId)
    {
        this.majorId = majorId;
    }

    public String getMajorName()
    {
        return majorName;
    }

    public void setMajorName(String majorName)
    {
        this.majorName = majorName;
    }

    public String getMajorPrefix()
    {
        return majorPrefix;
    }

    public void setMajorPrefix(String majorPrefix)
    {
        this.majorPrefix = majorPrefix;
    }
}
