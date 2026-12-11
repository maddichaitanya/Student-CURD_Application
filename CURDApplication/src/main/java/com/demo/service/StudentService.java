package com.demo.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.demo.dao.StudentDao;
import com.demo.model.Student;

@Service
public class StudentService {

	@Autowired
	private StudentDao sd;
	
	public Student createStudent(Student s) {
		return sd.save(s);
	}
	
	public Student findByIdStudent(int id) {
		return sd.findById(id).orElse(null);
	}
	
	public List<Student> findAll(){
		return sd.findAll();
	}
	
	public Student updateStudent(int id,Student updateDetail) {
		Student s=sd.findById(id).orElse(null);
		if(s != null) {
			s.setName(updateDetail.getName());
			s.setEmail(updateDetail.getEmail());
			s.setPersentage(updateDetail.getPersentage());
			
			return sd.save(s);
		}
		return null;
	}
	
	
	public void deleteStudent(int id) {
		sd.deleteById(id);
	}
}
