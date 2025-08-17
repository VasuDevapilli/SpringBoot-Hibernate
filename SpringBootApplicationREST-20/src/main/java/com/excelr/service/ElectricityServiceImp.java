package com.excelr.service;

import java.util.List;


import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.excelr.model.ElectricityBill;
import com.excelr.repo.ElectricityBillReo;

@Service
public  class ElectricityServiceImp implements ElectricityBillService{

	@Autowired private ElectricityBillReo repo;

	@Override
	public ElectricityBill saveBill(ElectricityBill electricity) {
		int uts=0;
		double tot=0.0,service_amt=120.00;
		uts=electricity.getCurrent_reading()-electricity.getPrevious_reading();
		if(uts<300)
		{
			tot=uts*1.75;
		}
		else if(uts>=300 && uts<700)
		{
			tot=uts*5.75;
		}
		else if(uts>700)
		{
			tot=uts*13.25;
		}
		electricity.setUnits(uts);
		electricity.setTotal_bill(tot);
		electricity.setService_charges(service_amt);
		return repo.save(electricity);
	}

	

	@Override
	public ElectricityBill getOneBill(int eid) {
		ElectricityBill getOne=repo.findById(eid).get();
		return getOne;
	}
	@Override
	public List<ElectricityBill> getAllBill() {
		List<ElectricityBill> all=(List<ElectricityBill>) repo.findAll();
		return all;
	}
	@Override
	public void deleteBill(int eid) {
		repo.deleteById(eid);

	}



	@Override
	public ElectricityBill updateBill(ElectricityBill electricity, int eid) {
		ElectricityBill oldRecord = repo.findById(eid).get();
		int uts=0;
		double tot=0.0,service_amt=188.00;
		uts=electricity.getCurrent_reading()-electricity.getPrevious_reading();
		if(uts<300)
		{
			tot=uts*1.75;
		}
		else if(uts>=300 && uts<700)
		{
			tot=uts*5.75;
		}
		else if(uts>700)
		{
			tot=uts*13.25;
		}
		oldRecord.setCname(electricity.getCname());
		oldRecord.setCurrent_reading(electricity.getCurrent_reading());
		oldRecord.setPrevious_reading(electricity.getPrevious_reading());
		oldRecord.setUnits(uts);
		oldRecord.setTotal_bill(tot);
		oldRecord.setService_charges(service_amt);
		
		return repo.save(oldRecord);
	}





	
	
	


}
