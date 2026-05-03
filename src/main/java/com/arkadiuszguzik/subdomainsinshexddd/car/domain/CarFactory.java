package com.arkadiuszguzik.subdomainsinshexddd.car.domain;

import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarResponse;

class CarFactory {

    static CarResponse mapToResponse(CarAggregate carAggregate){
        return new CarResponse(
                carAggregate.getCarEntity().getId(),
                carAggregate.getCarEntity().getEngineId(),
                carAggregate.getCarEntity().getEquipmentId());
    }
}
