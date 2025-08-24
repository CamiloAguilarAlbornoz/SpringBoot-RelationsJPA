package com.camilo.curso.springboot.jpa.relationship.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.camilo.curso.springboot.jpa.relationship.entities.Student;

public interface StudentRepository extends CrudRepository<Student, Integer> {

	@Query("SELECT s FROM Student s LEFT JOIN FETCH s.coursesList WHERE s.id =?1")
	public Optional<Student> findOneWithCourses(int id);
}
