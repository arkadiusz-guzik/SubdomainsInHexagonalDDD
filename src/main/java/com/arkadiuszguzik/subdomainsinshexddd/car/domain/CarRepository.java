package com.arkadiuszguzik.subdomainsinshexddd.car.domain;

import org.springframework.data.jpa.repository.JpaRepository;

interface CarRepository extends JpaRepository<CarEntity, Long> {
}
