package com.carrental.car_rental_service.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.carrental.car_rental_service.model.Car;

@Service
public class CarService {
    
    private List<Car> cars = new ArrayList<>();

    public CarService(){
        cars.add(new Car(1, "Model S", "Tesla", 150.0));
        cars.add(new Car(2, "Civic", "Honda", 50.0));
    }

    public List<Car> getAllCars() {
        return cars;
    }

    public Car getCarById(int id){
        return cars.stream().filter(c->c.getId() == id).findFirst().orElse(null);
    }

    public void addCar(Car car){
        cars.add(car);
    }
}
