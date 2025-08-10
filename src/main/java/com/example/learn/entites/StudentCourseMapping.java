package com.example.learn.entites;

import jakarta.persistence.*;

@Entity
@Table(name = "student_course_mapping")
@IdClass(StudentCourseMappingId.class)
public class StudentCourseMapping
{

	@Id
	@Column(name = "student_id")
	private int studentId;

	@Id
	@Column(name = "course_id")
	private int courseId;

	public StudentCourseMapping()
	{
	}

	public StudentCourseMapping(int studentId, int courseId)
	{
		this.studentId = studentId;
		this.courseId = courseId;
	}

	public int getStudentId()
	{
		return studentId;
	}

	public void setStudentId(final int studentId)
	{
		this.studentId = studentId;
	}

	public int getCourseId()
	{
		return courseId;
	}

	public void setCourseId(final int courseId)
	{
		this.courseId = courseId;
	}
}
