package com.student.controller;


import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.student.model.Student;
import com.student.service.StudentService;



@RestController
@RequestMapping("/student")
public class StudentController {
	
	@Autowired
	private StudentService studentService;

@PostMapping("/add")
	public ResponseEntity<Student> add(@RequestBody Student student ){
	Student addStudent = studentService.add(student);	
	return ResponseEntity.status(HttpStatus.CREATED).body(addStudent);
}

@GetMapping
public ResponseEntity<List<Student>> getAll(){
	
	List<Student> allStudent = studentService.getAll();
	
	return ResponseEntity.ok(allStudent);
}

@GetMapping("/{id}")
public ResponseEntity<Optional<Student>> getId(@PathVariable int id){
	
	Optional<Student> idStudent = studentService.getId(id);
	
	return ResponseEntity.ok(idStudent); 
}


@PutMapping("/{id}")
public ResponseEntity<Student> update(@PathVariable int id, @RequestBody Student studentDetails) {
    Student updateStudent =  studentService.update(id, studentDetails);
    return ResponseEntity.ok(updateStudent); 
}

@DeleteMapping("/{id}")
public ResponseEntity<String> delete(@PathVariable int id){
	 studentService.delete(id);
	return  ResponseEntity.status(HttpStatus.NO_CONTENT).body("Student remove successfully !");
	
}	
}
