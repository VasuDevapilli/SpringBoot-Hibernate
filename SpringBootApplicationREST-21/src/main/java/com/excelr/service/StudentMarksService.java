package com.excelr.service;

import java.util.List;

import com.excelr.model.Student_Marks;

public interface StudentMarksService {

	public Student_Marks saveMarks(Student_Marks student);
	public Student_Marks updateMarks(Student_Marks student);
	public Student_Marks getOneMarks(int sid);
	public void deleteMarks(int sid);
	public List<Student_Marks> getAllMarks();
}
