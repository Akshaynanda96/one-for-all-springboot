package com.example.learn.controllers;

import com.example.learn.dto.StudentCourseRequest;
import com.example.learn.entites.Course;
import com.example.learn.entites.Student;
import com.example.learn.services.StudentCourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping(path = "/api")
public class StudentControllers
{
	public final StudentCourseService studentCourseService;

	public StudentControllers(final StudentCourseService studentCourseService)
	{
		this.studentCourseService = studentCourseService;
	}

	@PostMapping("/student-course")
	public ResponseEntity<String> saveStudentCourse(@RequestBody StudentCourseRequest request)
	{
		Student student = new Student();
		student.setName(request.getName());
		student.setEmail(request.getEmail());

		Course course = new Course();
		course.setCourseCode(request.getCourseCode());

		studentCourseService.saveStudentAndCourse(student, course);
		return ResponseEntity.ok("Data saved successfully");
	}
}
