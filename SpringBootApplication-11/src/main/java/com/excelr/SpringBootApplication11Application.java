package com.excelr;
 
import java.util.LinkedList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import com.excelr.model.Mobiles;
import com.excelr.repo.MobileRepo;

@SpringBootApplication
public class SpringBootApplication11Application implements CommandLineRunner {
	
	@Autowired private MobileRepo repo;

	public static void main(String[] args) {
		SpringApplication.run(SpringBootApplication11Application.class, args);
	}

	@Override
	public void run(String... args) throws Exception {
		List<Mobiles> mobile=new LinkedList<>();
		mobile.add(new Mobiles(963025861,"MIy2","Mi",16,9,"anroid","snapdrgon",54698855,45896.10,6,108));
		mobile.add(new Mobiles(963025881,"Vivo","vivo",16,9,"anroid","vigrus",448855,42896.12,46,48));		 
		mobile.add(new Mobiles(963025831,"oppo","i",19,9,"anroid","kitkat",4548855,15896.12,16,68));
		mobile.add(new Mobiles(963025821,"Samsung","samsung",16,9,"anroid","snapdrgon",548855,45896.12,16,68));
		 repo.saveAll(mobile);
		 System.out.println("New Mobile Records Inserted Succesfully....");
	}

}
