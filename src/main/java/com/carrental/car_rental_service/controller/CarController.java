package com.carrental.car_rental_service.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PatchMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.carrental.car_rental_service.dto.CarUpdateDto;
import com.carrental.car_rental_service.model.Car;
import com.carrental.car_rental_service.service.CarService;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/cars")
public class CarController {
    
    private final CarService carService;

    public CarController(CarService carService){
        this.carService = carService;
    }

    @GetMapping
    public List<Car> getAllCars() {
        return carService.getAllCars();
    }

    @GetMapping("/{id}")
    public Car getCarById(@PathVariable int id){
        return carService.getCarById(id);
    } 

    @PostMapping
    public String addCar(@Valid @RequestBody CarUpdateDto dto){
        carService.addCar(dto);
        return "Car added successfully";
    }

    @PatchMapping("/{id}")
    public Car partiallyUpdateCar(@PathVariable int id,@Valid @RequestBody CarUpdateDto dto){
        return carService.updateCarPartially(id, dto);
    }
}

