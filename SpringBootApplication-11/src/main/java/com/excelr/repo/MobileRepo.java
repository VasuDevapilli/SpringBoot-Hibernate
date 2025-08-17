package com.excelr.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.excelr.model.Mobiles;

@Repository
public interface MobileRepo extends CrudRepository<Mobiles, Integer> {


	

	
}
