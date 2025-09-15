package com.student.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.student.model.Student;
import com.student.repository.StudentRepository;

@Service
public class StudentService {
	
		@Autowired
		private StudentRepository studentRepository;

		public Student add(Student student) {
			return studentRepository.save(student);
		}

	public List<Student> getAll(){
		return studentRepository.findAll();
	}
	
	public Optional<Student> getId(int id ) {
		return studentRepository.findById(id);
	}
	
	public Student update(int id,Student studentDetails) {
		return studentRepository.findById(id).map(student ->{
				student.setName(studentDetails.getName());
				student.setId(studentDetails.getId());
				return studentRepository.save(student);
		}).orElseThrow(()-> new RuntimeException("student not found !"+id));
	}
	
	public void delete(int id ) {
		studentRepository.deleteById(id);
	}

}
