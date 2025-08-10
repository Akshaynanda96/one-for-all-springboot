package com.example.learn.dto;

public class StudentCourseRequest {

    private String Name;
    private String Email;
    private int courseCode;

	public StudentCourseRequest()
	{
	}

	public StudentCourseRequest(final String name, final String email, final int courseCode)
	{
		Name = name;
		Email = email;
		this.courseCode = courseCode;
	}

	public String getName()
	{
		return Name;
	}

	public void setName(final String name)
	{
		Name = name;
	}

	public String getEmail()
	{
		return Email;
	}

	public void setEmail(final String email)
	{
		Email = email;
	}

	public int getCourseCode()
	{
		return courseCode;
	}

	public void setCourseCode(final int courseCode)
	{
		this.courseCode = courseCode;
	}
}
