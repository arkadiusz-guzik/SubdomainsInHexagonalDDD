package com.arkadiuszguzik.subdomainsinshexddd.car.dto.event;

public record CarNotFound(String message) implements CarRelatedFailureEvent{

    @Override
    public String getErrorMessage() {
        return message;
    }
}
