package com.arkadiuszguzik.subdomainsinshexddd.car.dto.event;

import com.arkadiuszguzik.subdomainsinshexddd.car.domain.equipment.Equipment;
import com.arkadiuszguzik.subdomainsinshexddd.shared.PublishedEvent;

public record EquipmentCreated(String id, Equipment value) implements CarRelatedEvent, PublishedEvent {

}
