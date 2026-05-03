package com.arkadiuszguzik.subdomainsinshexddd.car.domain.infrastructure;

import com.arkadiuszguzik.subdomainsinshexddd.car.domain.CarFacade;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarRequest;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
class CarController {

    private final CarFacade carFacade;

    @PostMapping("/create")
    CarResponse createCar(CarRequest carRequest) {
        return carFacade.createCar(carRequest);
    }

    @PutMapping("/engine")
    CarResponse updateEngine(Long sysCarId, CarRequest carRequest){
        return carFacade.updateEngine(sysCarId, carRequest);
    }
}
