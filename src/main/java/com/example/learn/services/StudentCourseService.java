package com.example.learn.services;

import com.example.learn.entites.*;
import com.example.learn.enumeratior.CourseName;
import com.example.learn.repositories.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class StudentCourseService
{

	private static final Logger logger = LogManager.getLogger(StudentCourseService.class);

	private final StudentRepository studentRepository;
	private final CourseRepository courseRepository;
	private final StudentCourseMappingRepository mappingRepository;

	public StudentCourseService(final StudentRepository studentRepository, final CourseRepository courseRepository, final StudentCourseMappingRepository mappingRepository)
	{
		this.studentRepository = studentRepository;
		this.courseRepository = courseRepository;
		this.mappingRepository = mappingRepository;
	}

	@Transactional
	public void saveStudentAndCourse(Student student, Course course) {
		logger.info("Saving student and course");

		// ✅ Validate course code against enum
		CourseName courseEnum = CourseName.get(course.getCourseCode());
		if (courseEnum == CourseName.UNKNOWN) {
			throw new IllegalArgumentException("Invalid course code: " + course.getCourseCode());
		}

		// ✅ Check student by email
		Student existingStudent = studentRepository.findByStudentEmail(student.getEmail());
		Student finalStudent = (existingStudent == null)
									   ? studentRepository.save(student)
									   : existingStudent;

		// ✅ Check course by course code (integer)
		Course existingCourse = courseRepository.findByCourse(course.getCourseCode());
		Course finalCourse = (existingCourse == null)
									 ? courseRepository.save(course)
									 : existingCourse;

		// ✅ Check mapping
		boolean mappingExists = mappingRepository.existsByStudentIdAndCourseId(
				finalStudent.getId(), finalCourse.getId()
		);
		if (!mappingExists) {
			mappingRepository.save(new StudentCourseMapping(finalStudent.getId(), finalCourse.getId()));
			logger.info("Mapping created");
		} else {
			logger.info("Mapping already exists");
		}
	}
}
