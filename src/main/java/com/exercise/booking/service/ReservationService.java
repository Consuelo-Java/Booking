package com.exercise.booking.service;

import com.exercise.booking.entities.*;
import com.exercise.booking.repositories.EventRepository;
import com.exercise.booking.repositories.ReservationRepository;
import com.exercise.booking.repositories.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.List;

@Service
public class ReservationService {

    @Autowired
    private ReservationRepository reservationRepository;
    @Autowired private
    UserRepository userRepository;
    @Autowired
    private EventRepository eventRepository;
    @Autowired
    private PaymentService paymentService;

    public Reservation createReservation(Long userId, Long eventId, BigDecimal toPayAmount) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));

        if (reservationRepository.existsByUserAndEvent(user, event)) {
            throw new RuntimeException("User already booked this event");
        }

        if (event.getReservations().size() >= event.getMaxSeats()) {
            throw new RuntimeException("Event is fully booked");
        }

        boolean discount = reservationRepository.findByUser(user).size() >= 3;

        Reservation reservation = new Reservation();
        reservation.setUser(user);
        reservation.setEvent(event);
        reservation.setReservationDate(LocalDateTime.now());

        Reservation saved = reservationRepository.save(reservation);
        paymentService.createPayment(saved, discount, toPayAmount);

        return saved;
    }

    public List<Reservation> getReservationsByUser(Long userId) {
        User user = userRepository.findById(userId)
                .orElseThrow(() -> new RuntimeException("User not found"));
        return reservationRepository.findByUser(user);
    }

    public List<Reservation> getReservationsByEvent(Long eventId) {
        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new RuntimeException("Event not found"));
        return reservationRepository.findByEvent(event);
    }

    public void cancelReservation(Long reservationId) {
        Reservation reservation = reservationRepository.findById(reservationId)
                .orElseThrow(() -> new RuntimeException("Reservation not found"));

        Payment payment = reservation.getPayment();
        if (payment != null && payment.getPaymentStatus() != PaymentStatus.COMPLETED &&
                payment.getPaymentStatus() != PaymentStatus.FAILED) {
            reservationRepository.delete(reservation);
        } else {
            throw new RuntimeException("Cannot cancel a paid or failed reservation");
        }
    }
}
