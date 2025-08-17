package com.excelr.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.model.Employe;
import com.excelr.repo.EmployeRepo;

@Service
public class EmployeServiceImp implements EmployeService {
	
	 @Autowired EmployeRepo repo;

	@Override
	public Employe saveEmps(Employe emp) {
		Employe save = repo.save(emp);
		return save;
	}
	@Override
	public List<Employe> getAllEmps() {
		List<Employe> saveall = (List<Employe>) repo.findAll();
		return saveall;
	}
	@Override
	public void deleteEmp(int empid) {
		repo.deleteById(empid);
	}
	@Override
	public Employe updateEmp(Employe emp, int empid) {

		Employe oldRecord = repo.findById(empid).get();
		oldRecord.getid(emp.getEmpid());
		oldRecord.getEmpname(emp.getEmpname());
		oldRecord.setDepartment(emp.getDepartment());
		oldRecord.setSalary(emp.getSalary());
		return repo.save(oldRecord);
	}


}
