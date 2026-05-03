package com.arkadiuszguzik.subdomainsinshexddd.car.dto.event;

public record CardUpdateFailed(String message) implements CarRelatedFailureEvent{
    @Override
    public String getErrorMessage() {
        return message;
    }
}
