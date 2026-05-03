package com.arkadiuszguzik.subdomainsinshexddd.car.domain.infrastructure.exception;

public class CarNotFoundException extends RuntimeException {

    public CarNotFoundException(String message){
        super(message);
    }


}
