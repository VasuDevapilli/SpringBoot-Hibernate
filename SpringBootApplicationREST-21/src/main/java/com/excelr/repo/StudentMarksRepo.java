package com.excelr.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.excelr.model.Student_Marks;

@Repository
public interface StudentMarksRepo extends CrudRepository<Student_Marks, Integer> {

}
