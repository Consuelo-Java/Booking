package com.exercise.booking.converter;

import com.exercise.booking.dto.ReservationDTO;
import com.exercise.booking.entities.Event;
import com.exercise.booking.entities.Reservation;
import com.exercise.booking.entities.User;
import org.springframework.stereotype.Component;

@Component
public class ReservationConverter {

    public ReservationDTO toDTO(Reservation reservation) {
        if (reservation == null) return null;
        return new ReservationDTO(
                reservation.getId(),
                reservation.getUser().getId(),
                reservation.getEvent().getId(),
                reservation.getReservationDate()
        );
    }

    public Reservation toEntity(ReservationDTO dto, User user, Event event) {
        if (dto == null || user == null || event == null) return null;
        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setEvent(event);
        reservation.setReservationDate(dto.getReservationDate());
        return reservation;
    }
}
