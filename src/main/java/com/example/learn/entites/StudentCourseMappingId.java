package com.example.learn.entites;

import java.io.Serializable;
import java.util.Objects;

public class StudentCourseMappingId
		implements Serializable
{

	private int studentId;
	private int courseId;

	public StudentCourseMappingId()
	{
	}

	public StudentCourseMappingId(int studentId, int courseId)
	{
		this.studentId = studentId;
		this.courseId = courseId;
	}

	@Override
	public boolean equals(Object o)
	{
		if (this == o) {return true;}
		if (!(o instanceof final StudentCourseMappingId that)) {return false;}
		return studentId == that.studentId && courseId == that.courseId;
	}

	@Override
	public int hashCode()
	{
		return Objects.hash(studentId, courseId);
	}
}