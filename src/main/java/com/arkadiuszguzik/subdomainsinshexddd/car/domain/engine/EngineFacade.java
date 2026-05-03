package com.arkadiuszguzik.subdomainsinshexddd.car.domain.engine;

import com.arkadiuszguzik.subdomainsinshexddd.car.dto.event.EngineCreated;
import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
public class EngineFacade {

    private final EngineSaver engineSaver;

    public Engine save(EngineCreated engineCreated){
        return engineSaver.save();
    }
}
