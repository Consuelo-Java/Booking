package com.exercise.booking.controller;

import com.exercise.booking.converter.ReservationConverter;
import com.exercise.booking.dto.ReservationDTO;
import com.exercise.booking.service.ReservationService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/reservations")
public class ReservationController {

    @Autowired
    private ReservationService reservationService;
    @Autowired
    private ReservationConverter reservationConverter;

    @PostMapping
    public ReservationDTO createReservation(@RequestParam Long userId, @RequestParam Long eventId, @RequestParam Long toPayAmount) {
        return reservationConverter.toDTO(reservationService.createReservation(userId, eventId, BigDecimal.valueOf(toPayAmount)));
    }

    @GetMapping("/user/{userId}")
    public List<ReservationDTO> getReservationsByUser(@PathVariable Long userId) {
        return reservationService.getReservationsByUser(userId).stream()
                .map(reservationConverter::toDTO)
                .collect(Collectors.toList());
    }

    @GetMapping("/event/{eventId}")
    public List<ReservationDTO> getReservationsByEvent(@PathVariable Long eventId) {
        return reservationService.getReservationsByEvent(eventId).stream()
                .map(reservationConverter::toDTO)
                .collect(Collectors.toList());
    }

    @DeleteMapping("/{id}")
    public void cancelReservation(@PathVariable Long id) {
        reservationService.cancelReservation(id);
    }
}
