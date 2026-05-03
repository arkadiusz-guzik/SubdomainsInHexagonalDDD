package com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine;

import org.springframework.data.jpa.repository.JpaRepository;

interface EngineComponentRepository extends JpaRepository<EngineComponentEntity, Long> {
}
