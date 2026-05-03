package com.arkadiuszguzik.subdomainsinshexddd.car.domain.equipment;

import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarRequest;
import lombok.Getter;

import java.util.List;

public interface Equipment {

    static Equipment create(CarRequest carRequest) {
        return new EquipmentImpl(carRequest);
    }
}

@Getter
class EquipmentImpl implements Equipment {

    private List<EquipmentComponentEntity> componentEntity;
    private EquipmentSpecificationEntity specificationEntity;

    public EquipmentImpl(CarRequest carRequest) {
        this.componentEntity = null;
        this.specificationEntity = null;
    }
}

