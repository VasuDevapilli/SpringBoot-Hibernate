package com.excelr.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


import com.excelr.model.Student_Marks;
import com.excelr.service.StudentMarksService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;


@RestController
public class StudentMarksController {
	
	
	@Autowired private StudentMarksService service;
	@PostMapping("/save")
	public String saveDate(@RequestBody Student_Marks student) {
		Student_Marks saveMyMarks=service.saveMarks(student);
		String message=null;
		if(saveMyMarks!=null)
		{
			message="Marks Saved successfully";
		}
		else
		{
			message="Marks Not Saved";
		}
		return message;	
		
		
	}
	
	@GetMapping("get/{sid}")
	public Student_Marks getMarks(@PathVariable int sid) {
		Student_Marks get =service.getOneMarks(sid);
		return get;
		
	}
	@GetMapping("")
	

}
