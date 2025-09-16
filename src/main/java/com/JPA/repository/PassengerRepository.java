package com.JPA.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;


import com.JPA.entity.Passenger;


@Repository
public interface PassengerRepository  extends JpaRepository<Passenger, Integer> {
    Passenger findByEmail(String email); // 1st approch
    
    
}
