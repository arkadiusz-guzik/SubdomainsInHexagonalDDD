package com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine;

import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarRequest;

import java.util.List;

import static com.arkadiuszguzik.subdomainsinshexddd.shared.Preconditions.checkArgument;

class EngineImpl implements Engine {

    private List<EngineComponentEntity> componentEntity;
    private EngineSpecificationEntity specificationEntity;

    public EngineImpl(CarRequest carRequest) {
        checkArgument(carRequest.getEngineId() != null, "EngineId can not be null");
        this.componentEntity = null;
        this.specificationEntity = null;
    }

    @Override
    public void update(CarRequest carRequest) {
        //do update
    }
}
