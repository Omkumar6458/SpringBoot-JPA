package com.JPA.runner;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

import com.JPA.entity.Passenger;
import com.JPA.repository.PassengerRepository;


@Component
public class MyRunner implements CommandLineRunner {
@Autowired
PassengerRepository passRepo;

	@Override
	public void run(String... args) throws Exception {
		// TODO Auto-generated method stub
      
		/*
		Passenger p = new Passenger();
		p.setPassengerId(101);
		p.setFirstName("Om kumar");
		p.setLastName("Sinha");
		p.setEmail("omkumar@gmail.com");
		p.setSeatNo(20);
		
		passRepo.save(p);
		
		
		List<Passenger> passengerlist = passRepo.findAll();
		
		passengerlist.forEach(passenger ->{
		
			System.out.println(passenger.getFirstName()+ " "+ passenger.getLastName()+ " "+ passenger.getEmail()+ " "+ passenger.getSeatNo());
			
		});
		
		*/
		
	
		
		Passenger p = passRepo.findByEmail("omkumar@gmail.com");

		if (p != null) {
		    System.out.println(p.getFirstName() + " " + p.getLastName());
		} else {
		    System.out.println("No passenger found with this email!");
		}

		
		
	}

}
