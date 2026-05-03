package com.arkadiuszguzik.subdomainsinshexddd.car.domain.infrastructure.exception;

import com.arkadiuszguzik.subdomainsinshexddd.car.dto.event.CarRelatedEvent;

public class CarException extends RuntimeException {

    public CarException(String message){
        super(message);
    }
}
