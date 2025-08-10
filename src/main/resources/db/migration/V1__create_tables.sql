
drop TABLE IF EXISTS students;

CREATE TABLE students (
	id SERIAL PRIMARY KEY,
	name VARCHAR(100) NOT NULL,
	email VARCHAR(150) NOT NULL UNIQUE
);

drop TABLE IF EXISTS courses;
CREATE TABLE courses (
	id SERIAL PRIMARY KEY,
	course_name VARCHAR(100) NOT NULL UNIQUE
);


drop TABLE IF EXISTS student_course_mapping;
CREATE TABLE student_course_mapping (
	student_id INT NOT NULL,
	course_id INT NOT NULL,
	PRIMARY KEY (student_id, course_id),
	FOREIGN KEY (student_id) REFERENCES students(id) ON DELETE CASCADE,
	FOREIGN KEY (course_id) REFERENCES courses(id) ON DELETE CASCADE
);

-- Insert a student
INSERT INTO students (name, email) VALUES ('John Doe', 'john@example.com');

-- Insert courses
INSERT INTO courses (course_name) VALUES ('Math'), ('Science');

-- Map student to courses
INSERT INTO student_course_mapping (student_id, course_id) VALUES (1, 1), (1, 2);