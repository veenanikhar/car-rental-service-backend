package com.carrental.car_rental_service.model;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;

@Entity
public class Car {
    @Id
    private int id;
    private String model;
    private String brand;
    private double pricePerDay;
    
    public Car() {}
    
    public Car(int id, String model, String brand, double pricePerDay ){
        this.id = id;
        this.model = model;
        this.brand = brand;
        this.pricePerDay = pricePerDay;
    }

    public int getId() {
        return id;
    }

    public String getModel() {
        return model;
    }

    public String getBrand() {
        return brand;
    }

    public double getPricePerDay() {
        return pricePerDay;
    }

}
