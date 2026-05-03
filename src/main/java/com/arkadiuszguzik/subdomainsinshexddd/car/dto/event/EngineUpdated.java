package com.arkadiuszguzik.subdomainsinshexddd.car.dto.event;

import com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine.Engine;

public class EngineUpdated implements CarRelatedEvent {
    public EngineUpdated(String id, Engine value) {
    }
}
