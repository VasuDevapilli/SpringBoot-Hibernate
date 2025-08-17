package com.excelr.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.excelr.model.Employee;

@Repository
public interface EmployeeRepo extends CrudRepository<Employee, Integer> {

}



	
	

