package com.excelr.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.excelr.model.Product;

@Repository
public interface ProductRepo extends CrudRepository<Product, Integer> {

}
