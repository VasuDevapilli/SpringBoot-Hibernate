package com.excelr.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.model.Employe;
import com.excelr.repo.EmpoyeRepo;

@Service
public class EmployeServiceImp implements EmployeService {

	 @Autowired EmpoyeRepo repo;
	
	@Override
	public Employe saveEmploye(Employe employe) {
		Employe save = repo.save(employe);
		return save;

	}

	
	@Override
	public Employe updateEmploye(Employe employe, int empid) {
		Employe oldRecord = repo.findById(empid).get();
		oldRecord.setEmpid (employe.getEmpid());
		oldRecord.setEmpname(employe.getEmpname());
		oldRecord.setDesignation(employe.getDesignation());
		oldRecord.setSalary(employe.getSalary());
		return repo.save(oldRecord);
	}

	@Override
	public void deleteEmploye(int empid) {
		repo.deleteById(empid);
	}



	@Override
	public List<Employe> getAllEmployes() {
		List<Employe> saveall = (List<Employe>) repo.findAll();
		return saveall;

	}


	@Override
	public Employe updateEmploye(Employe employe) {
		// TODO Auto-generated method stub
		return null;
	}

	
}
