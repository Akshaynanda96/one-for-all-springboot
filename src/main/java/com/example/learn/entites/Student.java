package com.example.learn.entites;

import jakarta.persistence.*;

import org.springframework.stereotype.Indexed;

@Indexed
@Entity
@Table(name = "students")
public class Student
{
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "students_id_seq")
	@SequenceGenerator(name = "students_id_seq", sequenceName = "students_id_seq", allocationSize = 1)
	private int id;

	@Column(nullable = false, length = 100)
	private String name;

	@Column(nullable = false, length = 150, unique = true, name = "email")
	private String email;

	public int getId()
	{
		return id;
	}

	public void setId(final int id)
	{
		this.id = id;
	}

	public String getName()
	{
		return name;
	}

	public void setName(final String name)
	{
		this.name = name;
	}

	public String getEmail()
	{
		return email;
	}

	public void setEmail(final String email)
	{
		this.email = email;
	}
}
