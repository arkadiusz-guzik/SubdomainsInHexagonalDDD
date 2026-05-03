package com.arkadiuszguzik.subdomainsinshexddd.car.domain.equipment;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

@Entity
@Table(name = "equipment_specification")
class EquipmentSpecificationEntity {

    @Id
    @Column(name = "equipment_specification_id")
    private long id;

    @Column(name = "category")
    private String category;

    @Column(name = "description")
    private String description;
}
