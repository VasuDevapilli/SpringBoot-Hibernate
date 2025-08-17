package com.excelr.repo;

import org.springframework.data.repository.CrudRepository;

import com.excelr.model.Employee;

public interface EmployeeRepo extends CrudRepository<Employee, Integer>  {

}
