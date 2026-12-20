package com.ecom.paymentservice.service;

import com.ecom.paymentservice.model.Payment;
import com.ecom.paymentservice.model.PaymentStatus;
import com.ecom.paymentservice.repository.PaymentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class PaymentService {

    private final PaymentRepository paymentRepository;

    public Integer initiatePayment(Map<String, String> event) throws RuntimeException {

        Payment payment = Payment.builder()
                .orderId(event.get("orderId"))
                .customerId(event.get("customerId"))
                .amount(new BigDecimal(event.get("amount")))
                .paymentMethod(event.get("paymentMethod"))
                .paymentStatus(PaymentStatus.COMPLETED)
                .build();

        Payment createdPayment = paymentRepository.save(payment);

        log.info("Payment of {} against order {} for customer {} has been completed via {}.",
                event.get("amount"), event.get("orderId"), event.get("customerId"), event.get("paymentMethod"));

        return createdPayment.getId();
    }
}
