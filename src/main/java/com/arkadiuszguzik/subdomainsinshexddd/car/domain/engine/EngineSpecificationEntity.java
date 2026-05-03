package com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "engine_specification")
class EngineSpecificationEntity {

    @Id
    @Column(name = "engine_specification_id")
    private long id;

    @Column(name = "horsepower")
    private int horsepower;

    @Column(name = "torque")
    private int torque;

    @Column(name = "fuel_type")
    private String fuelType;

    @Column(name = "displacement")
    private double displacement;
}
