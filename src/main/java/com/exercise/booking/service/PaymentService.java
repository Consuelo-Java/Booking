package com.exercise.booking.service;

import com.exercise.booking.entities.Payment;
import com.exercise.booking.entities.PaymentStatus;
import com.exercise.booking.entities.Reservation;
import com.exercise.booking.repositories.PaymentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Service
public class PaymentService {

    @Autowired
    private PaymentRepository paymentRepository;

    public void createPayment(Reservation reservation, boolean discount, BigDecimal toPayAmount) {
        BigDecimal finalAmount = discount ? toPayAmount.multiply(BigDecimal.valueOf(0.9)) : toPayAmount;

        Payment payment = new Payment();
        payment.setReservation(reservation);
        payment.setAmount(finalAmount);
        payment.setPaymentStatus(PaymentStatus.COMPLETED);
        payment.setPaymentDate(LocalDateTime.now());

        paymentRepository.save(payment);
    }

    public Payment getPaymentStatus(Long reservationId) {
        return paymentRepository.findAll().stream()
                .filter(p -> p.getReservation().getId().equals(reservationId))
                .findFirst()
                .orElseThrow(() -> new RuntimeException("Payment not found"));
    }

    public Payment retryPayment(Long reservationId) {
        Payment payment = getPaymentStatus(reservationId);
        if (payment.getPaymentStatus() == PaymentStatus.COMPLETED) {
            payment.setPaymentStatus(PaymentStatus.FAILED);
        } else {
            payment.setPaymentStatus(PaymentStatus.COMPLETED);
            payment.setPaymentDate(LocalDateTime.now());
        }
        return paymentRepository.save(payment);
    }
}
