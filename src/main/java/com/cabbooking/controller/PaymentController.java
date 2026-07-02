package com.cabbooking.controller;

import com.cabbooking.entity.Payment;
import com.cabbooking.service.PaymentService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaymentService paymentService;

    public PaymentController(
            PaymentService paymentService) {

        this.paymentService = paymentService;
    }

    @PostMapping
    public Payment createPayment(
            @RequestBody Payment payment) {

        return paymentService.createPayment(payment);
    }

    @GetMapping
    public List<Payment> getAllPayments() {

        return paymentService.getAllPayments();
    }

    @GetMapping("/{id}")
    public Payment getPayment(
            @PathVariable Long id) {

        return paymentService.getPaymentById(id);
    }

    @DeleteMapping("/{id}")
    public String deletePayment(
            @PathVariable Long id) {

        paymentService.deletePayment(id);

        return "Payment Deleted Successfully";
    }

}
