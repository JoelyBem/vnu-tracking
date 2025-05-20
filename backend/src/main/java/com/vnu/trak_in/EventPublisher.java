package com.vnu.trak_in;

import com.vnu.trak_in.user.AbstractEvent;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EventPublisher {
    private final ApplicationEventPublisher eventPublisher;

    public EventPublisher(ApplicationEventPublisher eventPublisher) {
        this.eventPublisher = eventPublisher;
    }

    public void publishEvent(List<AbstractEvent> events) {
        for (AbstractEvent event: events) {
            this.eventPublisher.publishEvent(event);
        }
    }
}
