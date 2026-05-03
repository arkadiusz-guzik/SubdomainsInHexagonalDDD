package com.arkadiuszguzik.subdomainsinshexddd.car.dto.event;

import com.arkadiuszguzik.subdomainsinshexddd.shared.PublishedEvent;

public record CarCreated(String id, String value) implements CarRelatedEvent, PublishedEvent {
}
