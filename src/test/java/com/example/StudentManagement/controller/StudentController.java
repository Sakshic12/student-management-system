package com.example.StudentManagement.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.example.StudentManagement.model.Student;
import com.example.StudentManagement.service.StudentService;

@RestController
@RequestMapping("/students")
@CrossOrigin
public class StudentController {
	
	  @Autowired
	    private StudentService service;

	    // GET all students
	    @GetMapping
	    public List<Student> getAllStudents() {
	        return service.getAllStudents();
	    }

	    // ADD student
	    @PostMapping
	    public Student addStudent(@RequestBody Student student) {
	        return service.saveStudent(student);
	    }

	    // DELETE student
	    @DeleteMapping("/{id}")
	    public void deleteStudent(@PathVariable Long id) {
	        service.deleteStudent(id);
	    }

	    // GET student by id
	    @GetMapping("/{id}")
	    public Student getStudent(@PathVariable Long id) {
	        return service.getStudentById(id);
	    }
	    @PutMapping("/{id}")
	    public Student updateStudent(@PathVariable Long id, @RequestBody Student student) {
	        Student existing = service.getStudentById(id);

	        if (existing != null) {
	            existing.setName(student.getName());
	            existing.setEmail(student.getEmail());
	            existing.setCourse(student.getCourse());
	            return service.saveStudent(existing);
	        }
	        return null;
	    }
	}

