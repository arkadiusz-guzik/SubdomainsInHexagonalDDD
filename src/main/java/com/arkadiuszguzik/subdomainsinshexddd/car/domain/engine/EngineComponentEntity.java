package com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "engine_component")
class EngineComponentEntity {

    @Id
    @Column(name = "engine_component_id")
    private long id;

    @Column(name = "engine_id")
    private long engineId;

    @Column(name = "name")
    private String name;

    @Column(name = "serial_number")
    private String serialNumber;
}
