package com.arkadiuszguzik.subdomainsinshexddd.car.domain;

import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarRequest;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;

@Entity
@Getter
@Table(name = "car")
class CarEntity {

    @Id
    @Column(name ="car_id")
    private long id;
    @Column(name = "engine_id")
    private long engineId;
    @Column(name = "equipment_id")
    private long equipmentId;

    public CarEntity(CarRequest carRequest){

    }

    public CarEntity() {

    }
}
