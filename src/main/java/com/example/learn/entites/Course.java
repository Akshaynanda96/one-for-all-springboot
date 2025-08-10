package com.example.learn.entites;

import jakarta.persistence.*;

import org.springframework.stereotype.Indexed;

@Indexed
@Table(name = "courses")
@Entity
public class Course
{
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "courses_id_seq") // ✅ correct name
	@SequenceGenerator(name = "courses_id_seq", sequenceName = "courses_id_seq", allocationSize = 1)
	private int id;

	@Column(name = "course_name", nullable = false, unique = true, length = 100)
	private String courseName;

	public int getId()
	{
		return id;
	}

	public void setId(final int id)
	{
		this.id = id;
	}

	public String getCourseName()
	{
		return courseName;
	}

	public void setCourseName(final String courseName)
	{
		this.courseName = courseName;
	}
}
