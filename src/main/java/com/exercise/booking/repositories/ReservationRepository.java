package com.exercise.booking.repositories;

import com.exercise.booking.entities.Event;
import com.exercise.booking.entities.Reservation;
import com.exercise.booking.entities.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ReservationRepository extends JpaRepository<Reservation, Long> {

    boolean existsByUserAndEvent(User user, Event event);

    List<Reservation> findByUser(User user);

    List<Reservation> findByEvent(Event event);
}
