package com.example.main.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.example.main.entity.Student;
import com.example.main.repository.StudentRepository;

@Service
public class StudentService {
	
   @Autowired private StudentRepository studentRepository;

	public Student saveStudent(Student student) {
		Student savedStudent = studentRepository.save(student);
		return savedStudent;
	}

	public List<Student> getStudentWithCourse() {
		List<Student> students = studentRepository.findAll();
		return students;
	}

	public Student getStudentWithCourseById(Long id) {
		Student student = studentRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Student not found"));
		return student;
	}

	
}
