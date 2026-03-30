package com.springbootframe.App3.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.springbootframe.App3.StudentRepository.StudentRepository;
import com.springbootframe.App3.model.StudentInfo;
@RestController
@CrossOrigin(origins = "http://localhost:5173")
public class StudentController {
	@Autowired
	StudentRepository StudentRepository;
	//http:localhost:8080/dltstudntinfo/4
	@DeleteMapping("dltstudntinfo/{id}")
	String dltstudentInfo(@PathVariable("id") Integer id) {
		StudentRepository.deleteById(id);
		return "deleted student information";
	}
	
	@PostMapping("insertStu")
	StudentInfo saveStudentInfo(@RequestBody StudentInfo StudentInfo){
		return StudentRepository.save(StudentInfo);
	}
	//http://localhost:8080/updatecolumn/3
	 @PatchMapping("updatecolumn/{id}")
	 StudentInfo updatecolumnInfo(@RequestBody StudentInfo studentInfo,@PathVariable("id") Integer id ) {
		StudentInfo datafromDB =  StudentRepository.findById(id).orElseThrow();
		datafromDB.setSname(studentInfo.getSname());
		 return StudentRepository.save(datafromDB);
	 }
	 
	//http:localhost:8080/updattudentInfo/1
	@PutMapping("updattudentInfo/{id}")
	StudentInfo upateStudentInfo(@RequestBody StudentInfo studentInfo, @PathVariable("id") Integer id) {
		StudentInfo datafromDB = StudentRepository.findById(id).orElseThrow();
		datafromDB.setSname(studentInfo.getSname());
		datafromDB.setCourse(studentInfo.getCourse());
		return StudentRepository.save(datafromDB);
	}
	 
	
	
	//http://localhost:8080/retrive
	@GetMapping("retrive")
	List<StudentInfo> getAllStudentInfo(){
		return StudentRepository.findAll();
	}
	
	
	//http://localhost:8080/singleInfo/1
	@GetMapping("singleInfo/{id}")
	StudentInfo getStudentdata(@PathVariable("id") Integer id){
		return StudentRepository.findById(id).orElseThrow();
	}
	
	
	
	

}
