package com.carrental.car_rental_service.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;

public class CarUpdateDto {
    @NotBlank(message = "Model cannot be empty")
    private String model;

    @NotBlank(message = "Brand cannot be empty")
    private String brand;

    @Min(value = 0, message = "Price per day must be >= 0")
    private double pricePerDay;
    
    public String getModel() {
        return model;
    }
    public String getBrand() {
        return brand;
    }
    public Double getPricePerDay() {
        return pricePerDay;
    }
    public void setModel(String model) {
        this.model = model;
    }
    public void setBrand(String brand) {
        this.brand = brand;
    }
    public void setPricePerDay(Double pricePerDay) {
        this.pricePerDay = pricePerDay;
    }

    
}
