package com.excelr.repo;

import org.springframework.data.repository.CrudRepository;

import com.excelr.model.Student;

public interface StudentRepo extends CrudRepository<Student, Integer> {

}
