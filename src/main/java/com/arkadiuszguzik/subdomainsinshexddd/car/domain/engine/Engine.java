package com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine;

import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarRequest;

public interface Engine {

    static Engine create(CarRequest carRequest) {
       return new EngineImpl(carRequest);
    }

    void update(CarRequest carRequest);
}


