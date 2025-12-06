package com.carrental.car_rental_service.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.carrental.car_rental_service.dto.CarUpdateDto;
import com.carrental.car_rental_service.exception.CarNotFoundException;
import com.carrental.car_rental_service.model.Car;
import com.carrental.car_rental_service.repository.CarRepository;

@Service
public class CarService {
    
    @Autowired
    private CarRepository carRepository;
    
    // private List<Car> cars = new ArrayList<>();

    // public CarService(){
    //     cars.add(new Car(1, "Model S", "Tesla", 150.0));
    //     cars.add(new Car(2, "Civic", "Honda", 50.0));
    // }

    public List<Car> getAllCars() {
        return carRepository.findAll();
    }

    public Car getCarById(int id){
        // return cars.stream().filter(c->c.getId() == id).findFirst().orElse(null);
        // return carRepository.findById(id).orElse(null);
        // return carRepository.findById(id).orElseThrow(()-> new RuntimeException("Car not found with id:" + id));
        return carRepository.findById(id).orElseThrow(()-> new CarNotFoundException("Car not found with id:" + id));
    }

    // public Car addCar(Car car){
    //     return carRepository.save(car);
    // }

    public void addCar(CarUpdateDto dto){
        Car car = new Car();
        car.setModel(dto.getModel());
        car.setBrand(dto.getBrand());
        car.setPricePerDay(dto.getPricePerDay());

        carRepository.save(car);
    }

    public Car updateCarPartially(int id, CarUpdateDto dto){
        // Car car = carRepository.findById(id).orElseThrow(()-> new RuntimeException("Car not found"));
        Car car = carRepository.findById(id).orElseThrow(()-> new CarNotFoundException("Car not found"));
        
        if(dto.getModel() != null){
            car.setModel(dto.getModel());
        }
        if (dto.getBrand() != null) {
        car.setBrand(dto.getBrand());
        }
        if (dto.getPricePerDay() != null) {
            car.setPricePerDay(dto.getPricePerDay());
        }

        return carRepository.save(car);
    }
}
