package com.camilo.curso.springboot.jpa.relationship.entities;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.Table;

@Entity
@Table(name = "courses")
public class Course {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Integer id;
	
	private String title;
	private String instructor;
	
	@ManyToMany(
		mappedBy = "coursesList"
	)
	private Set<Student> studentsList;
	
	public Course() {
		studentsList = new HashSet<>();
	}

	public Course(String title, String instructor) {
		this.title = title;
		this.instructor = instructor;
		studentsList = new HashSet<>();
	}

	public int getId() {
		return id;
	}

	public void setId(int id) {
		this.id = id;
	}

	public String getTitle() {
		return title;
	}

	public void setTitle(String title) {
		this.title = title;
	}

	public String getInstructor() {
		return instructor;
	}

	public void setInstructor(String instructor) {
		this.instructor = instructor;
	}

	public Set<Student> getStudentsList() {
		return studentsList;
	}

	public void setStudentsList(Set<Student> studentsList) {
		this.studentsList = studentsList;
	}

	public void setId(Integer id) {
		this.id = id;
	}
	
	public void addStudent(Student student) {
		this.studentsList.add(student);
	}
	
	public void removeStudent(Student student) {
		this.studentsList.remove(student);
	}

	@Override
	public String toString() {
		return "{"
				+ "\nid : " + id
				+ "\ntitle : " + title
				+ "\ninstructor : " + instructor
				+ "\n}";
	}

	@Override
	public int hashCode() {
		return id == null ? 0 : id.hashCode();
	}

	@Override
	public boolean equals(Object obj) {
		Course course = (Course) obj;
		return this.id != null && this.id.equals(course.id);
	}
}
