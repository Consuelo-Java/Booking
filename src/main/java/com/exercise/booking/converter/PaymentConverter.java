package com.exercise.booking.converter;

import com.exercise.booking.dto.PaymentDTO;
import com.exercise.booking.entities.Payment;
import com.exercise.booking.entities.Reservation;
import org.springframework.stereotype.Component;

@Component
public class PaymentConverter {

    public PaymentDTO toDTO(Payment payment) {
        if (payment == null) return null;
        return new PaymentDTO(
                payment.getId(),
                payment.getReservation().getId(),
                payment.getAmount(),
                payment.getPaymentStatus(),
                payment.getPaymentDate()
        );
    }

    public Payment toEntity(PaymentDTO dto, Reservation reservation) {
        if (dto == null || reservation == null) return null;
        Payment payment = new Payment();
        payment.setReservation(reservation);
        payment.setAmount(dto.getAmount());
        payment.setPaymentStatus(dto.getPaymentStatus());
        payment.setPaymentDate(dto.getPaymentDate());
        return payment;
    }
}
