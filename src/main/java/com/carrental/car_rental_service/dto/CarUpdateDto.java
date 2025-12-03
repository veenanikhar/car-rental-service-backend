package com.carrental.car_rental_service.dto;

public class CarUpdateDto {
    private String model;
    private String brand;
    private Double pricePerDay;
    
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
