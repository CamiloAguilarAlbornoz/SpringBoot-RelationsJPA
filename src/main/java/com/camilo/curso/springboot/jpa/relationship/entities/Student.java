package com.camilo.curso.springboot.jpa.relationship.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;

@Entity
@Table(name = "students")
public class Student {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private int id;
	
	private String name;
	private String lastName;
	
	@ManyToMany(
		cascade = {
			CascadeType.PERSIST,
			CascadeType.MERGE
		}
	)
	@JoinTable(
		name = "students_to_courses",
		joinColumns = @JoinColumn(name = "id_student_fk"),
		inverseJoinColumns = @JoinColumn(name = "id_course_fk"),
		uniqueConstraints = @UniqueConstraint(
			columnNames = {"id_student_fk", "id_course_fk"} // hay muchos alumnos que no pueden tener curso repetido y muchos cursos que no pueden tener curso repetido
		)
	)
	private Set<Course> coursesList;

	public Student() {
		coursesList = new HashSet<>();
	}

	public Student(String name, String lastName) {
		this.name = name;
		this.lastName = lastName;
		coursesList = new HashSet<>();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public Set<Course> getCoursesList() {
		return coursesList;
	}

	public void setCoursesList(Set<Course> coursesList) {
		this.coursesList = coursesList;
	}

	public void removeCourse(Course course) {
		coursesList.remove(course);	
	}

	public Student addCourse(Course firstCourse) {
		coursesList.add(firstCourse);
		return this;
	}
	
	@Override
	public String toString() {
		return "{"
				+ "\nid : " + id
				+ "\nname : " + name
				+ "\nlastName : " + lastName
				+ "\ncoursesList : [\n" 
				+ coursesList + "\n]\n"
				+ "}";
	}
}
