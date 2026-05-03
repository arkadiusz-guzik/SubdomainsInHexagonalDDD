package com.arkadiuszguzik.subdomainsinshexddd.car.domain;

import com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine.Engine;
import com.arkadiuszguzik.subdomainsinshexddd.car.domain.equipment.Equipment;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarRequest;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.event.*;
import com.arkadiuszguzik.subdomainsinshexddd.shared.PublishedEvent;
import com.arkadiuszguzik.subdomainsinshexddd.shared.Result;
import io.vavr.control.Try;
import lombok.Getter;

import java.util.LinkedList;
import java.util.List;
import java.util.stream.Collectors;

@Getter
class CarAggregate {

    private Long sysCarId;
    private CarEntity carEntity;
    private Engine engine;
    private Equipment equipment;

    private final List<CarRelatedEvent> events = new LinkedList<>();

    public static CarAggregate create(CarRequest carRequest) {
        return new CarAggregate().doCreate(carRequest);
    }

    private CarAggregate doCreate(CarRequest carRequest) {
        this.carEntity = new CarEntity(carRequest);
        this.engine = Engine.create(carRequest);
        this.equipment = Equipment.create(carRequest);

        this.events.add(new EngineCreated(this.sysCarId.toString(), this.engine));
        this.events.add(new EquipmentCreated(this.sysCarId.toString(), this.equipment));
        this.events.add(new CarCreated(this.sysCarId.toString(), this.carEntity));
        return this;
    }

    //Approach 1
    public CarAggregate updateEngine(CarRequest carRequest){
        this.engine.update(carRequest);
        this.events.add(new EngineUpdated(this.sysCarId.toString(), this.engine));
        return this;
    }

    //Approach 2 - but not for this case
    public Result<CardUpdateFailed, CarAggregate> updateEngine2(CarRequest carRequest) {
        return Try.run(() -> this.engine.update(carRequest))
                .toEither()
                .fold(event -> Result.failure(new CardUpdateFailed(event.getMessage())),
                        ignored -> Result.success(this)
                );
    }

    public List<PublishedEvent> publishedEvents() {
        return events.stream()
                .filter(PublishedEvent.class::isInstance)
                .map(PublishedEvent.class::cast)
                .collect(Collectors.toList());
    }
}
