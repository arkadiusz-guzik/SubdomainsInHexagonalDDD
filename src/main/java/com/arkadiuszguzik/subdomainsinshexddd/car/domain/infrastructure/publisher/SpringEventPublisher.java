package com.arkadiuszguzik.subdomainsinshexddd.car.domain.infrastructure.publisher;

import com.arkadiuszguzik.subdomainsinshexddd.shared.EventPublisher;
import com.arkadiuszguzik.subdomainsinshexddd.shared.PublishedEvent;
import lombok.RequiredArgsConstructor;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@RequiredArgsConstructor
class SpringEventPublisher implements EventPublisher {

    private final ApplicationEventPublisher applicationEventPublisher;

    @Override
    public void publish(PublishedEvent event) {
        applicationEventPublisher.publishEvent(event);
    }

    @Override
    public void publish(List<PublishedEvent> events) {
        events.forEach(this::publish);
    }
}
