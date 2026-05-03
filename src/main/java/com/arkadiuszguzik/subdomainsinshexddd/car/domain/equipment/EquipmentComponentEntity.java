package com.arkadiuszguzik.subdomainsinshexddd.car.domain.equipment;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "equipment_component")
class EquipmentComponentEntity {

    @Id
    @Column(name = "equipment_component_id")
    private long id;

    @Column(name = "equipment_id")
    private long equipmentId;

    @Column(name = "name")
    private String name;

    @Column(name = "type")
    private String type;
}
