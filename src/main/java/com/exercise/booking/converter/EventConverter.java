package com.exercise.booking.converter;

import com.exercise.booking.dto.EventDTO;
import com.exercise.booking.entities.Event;
import org.springframework.stereotype.Component;

@Component
public class EventConverter {

    public EventDTO toDTO(Event event) {
        if (event == null) return null;
        return new EventDTO(
                event.getId(),
                event.getTitle(),
                event.getDescription(),
                event.getDateTime(),
                event.getMaxSeats()
        );
    }

    public Event toEntity(EventDTO dto) {
        if (dto == null) return null;
        Event event = new Event();
        event.setTitle(dto.getTitle());
        event.setDescription(dto.getDescription());
        event.setDateTime(dto.getDateTime());
        event.setMaxSeats(dto.getMaxSeats());
        return event;
    }
}

