package com.excelr;

import java.util.LinkedList;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.excelr.model.Employee;
import com.excelr.repo.EmployeeRepo;
@SpringBootApplication
public class Application implements CommandLineRunner{
	
	@Autowired private EmployeeRepo repo;

	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
//		Employee e1=new Employee(101,"rohith",9000.99,"SW");
//		Employee e2=new Employee(102,"desuvasu",8000.99,"tester");
//		Employee e3=new Employee(103,"vinay",99000.99,"HW");
//		Employee e4=new Employee(104,"amulya",94000.99,"SW");
//		repo.save(e1);
//		repo.save(e2);
//		repo.save(e3);
//		repo.save(e4);	
		
		LinkedList<Employee> emps=new LinkedList<>();
		emps.add(new Employee(105,"aryan",94000.99,"SW"));
		emps.add(new Employee(106,"ksv",94000.99,"SW"));
		emps.add(new Employee(107,"sonu",94000.99,"SW"));
		repo.saveAll(emps);
		System.out.println("New Employee Records insterted successfully..............");
		
		
System.out.println("========GET ONE EMPLOYEE RECORD========");
Employee getOne=repo.findById(107).get();
System.out.println(getOne);

System.out.println("=======GET ALL EMPLOYEE RECORDS=========");
repo.findAll().forEach(getAllEmployee->{
System.out.println(getAllEmployee);
});

System.out.println("=============DELETE RECORDS========");
repo.deleteById(106);
System.out.println("one Records Deleted.....................");


System.out.println("=====UPDATE EMPLOYEEEE=============");
Employee oldRecord=repo.findById(101).get();
oldRecord.setEmpName("rohan");
oldRecord.setDesignation("Tester");
oldRecord.setSalary(35000.99);
repo.save(oldRecord);
System.out.println("Record Updated successfully...............");

	}



	}


