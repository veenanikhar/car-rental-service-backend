package com.carrental.car_rental_service.exception;

public class CarNotFoundException extends RuntimeException{
    public CarNotFoundException(String msg){
        super(msg);
    }    
}
