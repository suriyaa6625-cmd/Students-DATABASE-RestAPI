package controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import model.Student;

@RestController
	@RequestMapping("/students") 
	public class studentcontroller {

	   
	    private List<Student> studentList = new ArrayList<>();

	  
	    @GetMapping
	    public List<Student> getAllStudents() {
	        return studentList;
	    }

	   
	    @PostMapping
	    public String addStudent(@RequestBody Student student) {
	        studentList.add(student);
	        return "Student added successfully";
	    }

	   
	    @GetMapping("/{id}")
	    public Object getStudentById(@PathVariable int id) {
	        for (Student student : studentList) {
	            if (student.getId() == id) {
	                return student;
	            }
	        }
	        return "Student not found"; 	    }

	   	    @PutMapping("/{id}")
	    public String updateStudent(@PathVariable int id, @RequestBody Student updatedDetails) {
	        for (Student student : studentList) {
	            if (student.getId() == id) {
	                student.setName(updatedDetails.getName());
	                student.setCourse(updatedDetails.getCourse());
	                return "Student updated successfully";
	            }
	        }
	        return "Student not found";
	    }

	   
	    @DeleteMapping("/{id}")
	    public String deleteStudent(@PathVariable int id) {
	        for (Student student : studentList) {
	            if (student.getId() == id) {
	                studentList.remove(student);
	                return "Student deleted successfully";
	            }
	        }
	        return "Student not found";
	    }
	}

