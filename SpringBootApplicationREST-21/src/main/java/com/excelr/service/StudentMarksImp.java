package com.excelr.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;


import com.excelr.model.Student_Marks;
import com.excelr.repo.StudentMarksRepo;

@Service
public class StudentMarksImp implements StudentMarksService {

	@Autowired private StudentMarksRepo repo;
	@Override
	public Student_Marks saveMarks(Student_Marks student) {
		double tot=0.0,per=0.0;
		String gr=null,res=null;
		tot=student.getSub1()+student.getSub2()+student.getSub3();
		per=tot/3;
		if(per>=70)
		{
			gr="A grade";
		}
		else if(per>=60)
		{
			gr="B grade";
		}
		else if(per>=50)
		{
			gr="C grade";
		}
		if(student.getSub1()>=35 && student.getSub2()>=35 && student.getSub3()>=35)
		{
			res="Pass";
		}
		else

		{
			res="Fail";
		}
		student.setTotal(tot);
		student.setPercentage(per);
		student.setGrade(gr);
		return repo.save(student);

	}
	
	@Override
	public Student_Marks getOneMarks(int sid) {
		Student_Marks getOne =repo.findById(sid).get();
		return getOne;
		
	}
	@Override
	public List<Student_Marks> getAllMarks() {
		// TODO Auto-generated method stub
		return null;
	}
	

	@Override
	public void deleteMarks(int sid) {
		// TODO Auto-generated method stub

	}

	

	@Override
	public Student_Marks updateMarks(Student_Marks student) {
		// TODO Auto-generated method stub
		return null;
	}

	

}
