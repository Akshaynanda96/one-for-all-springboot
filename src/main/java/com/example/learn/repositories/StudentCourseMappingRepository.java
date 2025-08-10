package com.example.learn.repositories;

import com.example.learn.entites.StudentCourseMapping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentCourseMappingRepository
		extends JpaRepository<StudentCourseMapping, Integer>
{
	boolean existsByStudentIdAndCourseId(Integer studentId, Integer courseId);
}
