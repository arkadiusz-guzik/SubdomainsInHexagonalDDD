package com.arkadiuszguzik.subdomainsinshexddd.car.domain;

import com.arkadiuszguzik.subdomainsinshexddd.car.domain.infrastructure.exception.CarException;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarRequest;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.CarResponse;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.event.CarNotFound;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.event.CarRelatedFailureEvent;
import com.arkadiuszguzik.subdomainsinshexddd.car.dto.event.CardUpdateFailed;
import com.arkadiuszguzik.subdomainsinshexddd.shared.EventPublisher;
import com.arkadiuszguzik.subdomainsinshexddd.shared.Result;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;



@RequiredArgsConstructor
public class CarFacade {

    private final EventPublisher eventPublisher;
    private final CarAggregateRepository carAggregateRepository;

    @Transactional
    public CarResponse createCar(CarRequest carRequest) {
        CarAggregate car = CarAggregate.create(carRequest);
        eventPublisher.publish(car.publishedEvents());
        return CarFactory.mapToResponse(car);
    }

    @Transactional
    public CarResponse updateEngine(Long sysCarId, CarRequest carRequest) {
        CarAggregate carAggregate = carAggregateRepository.getOneByIdOrThrow(sysCarId);
        carAggregate.updateEngine(carRequest);
        eventPublisher.publish(carAggregate.publishedEvents());
        return CarFactory.mapToResponse(carAggregate);

    }

    @Transactional
    public CarResponse updateEngine2(Long sysCarId, CarRequest carRequest){
        return carAggregateRepository.getOneByIdOrThrow(sysCarId)
                .updateEngine2(carRequest)
                .mapFailure(CarRelatedFailureEvent.class::cast)
                .peekSuccess(car -> eventPublisher.publish(car.publishedEvents()))
                .map(CarFactory::mapToResponse)
                .getSuccessOrThrow(failure -> new CarException(failure.getErrorMessage()));
    }
}
