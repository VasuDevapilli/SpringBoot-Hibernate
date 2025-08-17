package com.excelr.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.excelr.model.Employe;



@Repository
public interface EmployeRepo extends CrudRepository<Employe, Integer> {

}
