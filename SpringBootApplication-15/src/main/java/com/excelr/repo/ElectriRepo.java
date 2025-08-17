package com.excelr.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.excelr.model.Electricity;


@Repository
public interface ElectriRepo extends CrudRepository<Electricity, Integer>{
	

}
