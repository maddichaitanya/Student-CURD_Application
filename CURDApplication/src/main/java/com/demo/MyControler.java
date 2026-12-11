package com.demo;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.demo.model.Student;
import com.demo.service.StudentService;

@RestController
public class MyControler {

	@Autowired
	private StudentService ss;
	
	@GetMapping
	public String m1() {
		return "Welcome to Student Page";
	}
	
	//Create
	@PostMapping("/Student")
	public Student createStudent(@RequestBody  Student s) {
		return ss.createStudent(s);
	}
	
	//getStudentById
	@GetMapping("/id/{id}")
	public Student StudentId(@PathVariable int id) {
		return ss.findByIdStudent(id);
	}
	
	@GetMapping("/all")
	public List<Student> all(){
		return ss.findAll();
	}
	
	@PutMapping("/update/{id}")
	public Student updateStudent(@PathVariable int id,@RequestBody Student updateDetail) {
		return ss.updateStudent(id, updateDetail);
	}
	
	@DeleteMapping("/delete/{id}")
	public String delete(@PathVariable int id) {
		ss.deleteStudent(id);
		return "Deleted Student Ok";
	}
	
}
