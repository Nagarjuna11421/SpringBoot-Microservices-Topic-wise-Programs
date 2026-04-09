package com.spring.web.controller;

import java.util.ArrayList;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.spring.web.binding.Student;
import com.spring.web.entity.StudentEntity;
import com.spring.web.repo.StudentRepo;
import com.spring.web.service.StudentService;

@Controller
public class StudentController {

	@Autowired
	private StudentService studentService;

    private final StudentRepo studentRepo;
    
    StudentController(StudentRepo studentRepo) {
        this.studentRepo = studentRepo;
    }

  
	
	@GetMapping("/enroll")
	public String loadForm(Model model) {
		
		loadFormData(model);
		
		return "enrollmentForm";
	}
	
	
	@PostMapping("/enroll/")
	public String enrollStudent(Student student, Model model) {
		
		studentService.enroleStudent(student);
		model.addAttribute("msg", "Student enrolled for a course successfully.");
		
		loadFormData(model);
		System.out.println(student);
		return "status";
	}
	
	
	@GetMapping("/enrolled-student-info")
	public String getEnrolledStudentData(Model model) {
		
		//studentService.getEnrolledStudentData();
		
		List<StudentEntity> StudentList = studentRepo.findAll();
		model.addAttribute("studentsData",StudentList);
		
		return "studentData";
	}
	
	@GetMapping("/updateForm")
	public String getRecordToUpdate(@RequestParam("sno") int sno, Model model) {
	    // 1. Get the data from DB using the ID passed from the link
	    Optional<StudentEntity> studentData = studentRepo.findById(sno);
	    
	    if(studentData.isPresent()) {
	        // 2. Push the data into the modelAttribute "student"
	        model.addAttribute("student", studentData.get());
	        
	        // 3. IMPORTANT: Re-load your dropdown/checkbox lists here 
	        // so they don't appear empty on the edit page
			/*
			 * model.addAttribute("courses", courseService.getAll());
			 * model.addAttribute("timings", timingService.getAll());
			 */ 
	        return "enrollmentForm"; // Return your JSP name
	    }
	    return "redirect:/viewAll"; // fallback if ID not found
	}

	
	@PostMapping("/update")
	public String updateStudentBySno(@PathVariable("sno") Integer sno, Model model) {
		Optional<StudentEntity> studentInfoById = studentRepo.findById(sno);
		StudentEntity studentResp = studentInfoById.get();
		//loadFormData(model);
		model.addAttribute("successMsg",studentResp);
		return "updateForm";
	}
	
	

	private void loadFormData(Model model) {
		List<String> courseList = new ArrayList<>();
		courseList.add("JAVA");
		courseList.add("PYTHON");
		courseList.add(".NET");
		courseList.add("AWS");
		courseList.add("LINUX");
		
		List<String> timings  = new ArrayList<>();
		timings.add("Morning");
		timings.add("Afternoon");
		timings.add("Evening");
		
		Student student = new Student();
		
		model.addAttribute("courses",courseList);
		model.addAttribute("timings",timings);
		model.addAttribute("student", student);
	}

}
