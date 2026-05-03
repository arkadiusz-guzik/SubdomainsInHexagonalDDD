package com.arkadiuszguzik.subdomainsinshexddd.car.dto.event;

import com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine.Engine;
import com.arkadiuszguzik.subdomainsinshexddd.shared.PublishedEvent;

public record EngineCreated(String id, Engine value) implements CarRelatedEvent, PublishedEvent {
}
