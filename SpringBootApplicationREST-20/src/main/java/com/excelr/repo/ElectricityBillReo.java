package com.excelr.repo;

import org.springframework.data.repository.CrudRepository;
import org.springframework.stereotype.Repository;

import com.excelr.model.ElectricityBill;

import jakarta.persistence.Id;


@Repository
public interface ElectricityBillReo extends CrudRepository<ElectricityBill, Integer> {

}
