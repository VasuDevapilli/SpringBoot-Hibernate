package com.excelr.service;

import java.util.List;

import com.excelr.model.ElectricityBill;

public interface ElectricityBillService {
	
	public ElectricityBill saveBill(ElectricityBill electricity);
	public ElectricityBill updateBill(ElectricityBill electricity,int eid);
	public ElectricityBill getOneBill(int eid);
	public void deleteBill(int eid);
	public List<ElectricityBill> getAllBill();

	
	
	

}
