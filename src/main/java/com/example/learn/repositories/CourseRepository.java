package com.example.learn.repositories;

import com.example.learn.entites.Course;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface CourseRepository
		extends JpaRepository<Course, Integer>
{
	@Query("SELECT s FROM Course s WHERE s.courseName = :courseName")
	Course findByName(@Param("courseName") String courseName);
}