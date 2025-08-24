package com.camilo.curso.springboot.jpa.relationship.repositories;

import java.util.Optional;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

import com.camilo.curso.springboot.jpa.relationship.entities.Course;

public interface CourseRepository extends CrudRepository<Course, Integer>{

	@Query("SELECT c FROM Course c LEFT JOIN FETCH c.studentsList WHERE c.id =?1")
	public Optional<Course> findOneWithStudents(int id);
}
