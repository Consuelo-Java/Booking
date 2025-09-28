package com.exercise.booking.controller;

import com.exercise.booking.converter.PaymentConverter;
import com.exercise.booking.dto.PaymentDTO;
import com.exercise.booking.service.PaymentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    @Autowired
    private PaymentService paymentService;
    @Autowired
    private PaymentConverter paymentConverter;

    @GetMapping("/{reservationId}")
    public PaymentDTO getPaymentStatus(@PathVariable Long reservationId) {
        return paymentConverter.toDTO(paymentService.getPaymentStatus(reservationId));
    }

    @PostMapping("/{reservationId}/retry")
    public PaymentDTO retryPayment(@PathVariable Long reservationId) {
        return paymentConverter.toDTO(paymentService.retryPayment(reservationId));
    }
}
