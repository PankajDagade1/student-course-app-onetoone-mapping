package com.example.main.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.main.entity.Student;
import com.example.main.service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {
	
	@Autowired 
	private StudentService studentService;

	
	@PostMapping
	public ResponseEntity<Student> saveStudent(@RequestBody Student student) {
		Student savedStudent = studentService.saveStudent(student);
		return new ResponseEntity<Student>(savedStudent, HttpStatus.CREATED);
	}
	
	@GetMapping
	public ResponseEntity<List<Student>> getStudentWithCourse() {
		List<Student> students = studentService.getStudentWithCourse();
		return new ResponseEntity<List<Student>>(students, HttpStatus.OK);
	}
	
	@GetMapping("/{id}")
	public ResponseEntity<Student> getStudentWithCourseById(@PathVariable Long id) {
		Student student = studentService.getStudentWithCourseById(id);
		return new ResponseEntity<Student>(student, HttpStatus.OK);
	}
}
