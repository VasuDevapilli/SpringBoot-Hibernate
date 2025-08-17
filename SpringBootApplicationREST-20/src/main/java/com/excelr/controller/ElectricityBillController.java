package com.excelr.controller;


import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import com.excelr.model.ElectricityBill;
import com.excelr.service.ElectricityBillService;

@RestController
public class ElectricityBillController {

	@Autowired private ElectricityBillService service;
	
	
	@PostMapping("/save")
	public String saveData(@RequestBody ElectricityBill electricity) {
		ElectricityBill saveMyBillData=service.saveBill(electricity);
		String message=null;
		if(saveMyBillData!=null)
		{
			message="Data Saved successfully";
		}
		else
		{
			message="Data Not Saved";
		}
		return message;	
	}
	
	@GetMapping("get/{eid}")
	public ElectricityBill getOneRecord(@PathVariable int eid)
	{
		ElectricityBill get=service.getOneBill(eid);
		return get;
	}
	@GetMapping("getAll")
	public List<ElectricityBill> getAllConsumerRecord()
	{
		List<ElectricityBill> listOfConsumers=service.getAllBill();
		return listOfConsumers;
	}
	@DeleteMapping("/delete/{eid}")
	public void delete(@PathVariable int eid)
	{
		
		service.deleteBill(eid);
		
	}
	@PutMapping("/update/{eid}")

	public ElectricityBill updateConsumerRecords(@RequestBody ElectricityBill electricity, @PathVariable int eid ) {
		ElectricityBill updateRecord =service.updateBill(electricity, eid);
		return updateRecord;
	}
}

