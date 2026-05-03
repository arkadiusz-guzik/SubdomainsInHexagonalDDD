package com.arkadiuszguzik.subdomainsinshexddd.car.domain.infrastructure.handler;

import com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine.EngineFacade;
import com.arkadiuszguzik.subdomainsinshexddd.car.domain.equipment.Equipment;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.event.CarCreated;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.event.EngineCreated;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.event.EquipmentCreated;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;

@Slf4j
@Component
@RequiredArgsConstructor
class CarEventHandler {

    private final EngineFacade engineFacade;
    private final EquipmentFacade equipmentFacade;

    @EventListener
    void handle(CarCreated event) {
        log.info("Car created: id={}, value={}", event.id(), event.value());
    }

    @EventListener
    void handle(EngineCreated event) {
        engineFacade.save(event);
    }

    @EventListener
    void handle(EquipmentCreated event) {
        equipmentFacade.save(event);
    }
}
