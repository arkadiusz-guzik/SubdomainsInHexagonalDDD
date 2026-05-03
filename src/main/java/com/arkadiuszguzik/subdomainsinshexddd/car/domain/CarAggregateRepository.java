package com.arkadiuszguzik.subdomainsinshexddd.car.domain;

import com.arkadiuszguzik.subdomainsinshexddd.car.domain.infrastructure.exception.CarNotFoundException;
import java.util.Optional;

interface CarAggregateRepository {

    Optional<CarAggregate> findById(Long sysCarId);

    default CarAggregate getOneByIdOrThrow(Long sysCarId){
        return this.findById(sysCarId).orElseThrow(()->new CarNotFoundException(sysCarId.toString()));
    }
}
