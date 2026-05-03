package com.arkadiuszguzik.subdomainsinshexddd.car.dto.event;

public interface CarRelatedFailureEvent extends CarRelatedEvent{
    String getErrorMessage();
}
