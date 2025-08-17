package com.excelr.service;

import com.excelr.model.Electricity;

public interface ElectricService  {
	
	public Electricity saveBill(Electricity electricity);
	public Electricity deleteBill(Electricity electricity);
	

}
