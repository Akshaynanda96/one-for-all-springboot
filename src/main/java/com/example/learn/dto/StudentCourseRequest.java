package com.example.learn.dto;

public class StudentCourseRequest {

    private String Name;
    private String Email;
    private String courseName;

	public StudentCourseRequest(final String name, final String email, final String courseName)
	{
		Name = name;
		Email = email;
		this.courseName = courseName;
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

	public String getCourseName() {
        return courseName;
    }

    public void setCourseName(String courseName) {
        this.courseName = courseName;
    }
}
