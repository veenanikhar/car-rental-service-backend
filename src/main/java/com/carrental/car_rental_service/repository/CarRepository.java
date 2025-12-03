package com.carrental.car_rental_service.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.carrental.car_rental_service.model.Car;

public interface CarRepository extends JpaRepository<Car, Integer>{
    
}
