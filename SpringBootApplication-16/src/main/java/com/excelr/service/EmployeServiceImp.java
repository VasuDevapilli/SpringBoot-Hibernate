package com.excelr.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.model.Employe;
@Service
public class EmployeServiceImp  implements EmployeService{
	

    
	@Override
	public Employe saveEmps(Employe emp) {
		Employe save = repo.save(emp);
		return save;
	}
	@Override
	public List<Employe> getAllEmps() {
		List<Employe> saveall = repo.findAll();
		return saveall;
	}
	@Override
	public void deleteEmp(int empNo) {
		repo.deleteById(empNo);
	}
	@Override
	public Employee updateEmp(Employee emp, int empNo) {

		Employe oldRecord = repo.findById(empNo).get();
		oldRecord.setEmpNo(emp.getEmpNo());
		oldRecord.setEmpName(emp.getEmpName());
		oldRecord.setDepartment(emp.getDepartment());
		oldRecord.setSalary(emp.getSalary());
		return repo.save(oldRecord);
	}
	@Override
	public Employe saveEmploye(Employe employe) {
		Employe save = repo.save(employe);
		return save;
	}
	@Override
	public Employe updateEmploye(Employe employe) {
		
		Employe oldRecord = repo.findById(empId).get();
		oldRecord.setEmpNo(employe.getempId());
		oldRecord.setEmpName(employe.getname());
		oldRecord.setDepartment(employe.getdepartment());
		oldRecord.setSalary(employe.getsalary());
		return repo.save(oldRecord);
		
	}
	@Override
	public Employe getOneEmploye(int id) {
		// TODO Auto-generated method stub
		return null;
	}
	@Override
	public void deleteEmploye(int id) {
		// TODO Auto-generated method stub
		
	}
	@Override
	public List<Employe> getAllEmployes() {
		// TODO Auto-generated method stub
		return null;
	}

	


	

	
}
