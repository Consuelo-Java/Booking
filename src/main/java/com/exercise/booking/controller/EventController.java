package com.exercise.booking.controller;

import com.exercise.booking.converter.EventConverter;
import com.exercise.booking.dto.EventDTO;
import com.exercise.booking.service.EventService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/events")
public class EventController {

    @Autowired
    private EventService eventService;
    @Autowired
    private EventConverter eventConverter;

    @GetMapping
    public List<EventDTO> getAllEvents() {
        return eventService.getAllEvents().stream()
                .map(eventConverter::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public EventDTO getEvent(@PathVariable Long id) {
        return eventConverter.toDTO(eventService.getEventById(id));
    }

    @PostMapping
    public EventDTO createEvent(@RequestBody EventDTO dto) {
        return eventConverter.toDTO(eventService.createEvent(eventConverter.toEntity(dto)));
    }

    @PutMapping("/{id}")
    public EventDTO updateEvent(@PathVariable Long id, @RequestBody EventDTO dto) {
        return eventConverter.toDTO(eventService.updateEvent(id, eventConverter.toEntity(dto)));
    }

    @DeleteMapping("/{id}")
    public void deleteEvent(@PathVariable Long id) {
        eventService.deleteEvent(id);
    }
}
