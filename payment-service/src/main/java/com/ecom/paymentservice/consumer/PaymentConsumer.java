package com.ecom.paymentservice.consumer;


import com.ecom.paymentservice.service.PaymentService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

import java.util.Map;

@Slf4j
@RequiredArgsConstructor
@Component
public class PaymentConsumer {

    private final PaymentService paymentService;
    private final KafkaTemplate<String, Map<String, String>> kafkaTemplate;

    @KafkaListener(topics = "order-created")
    public void consume(Map<String, String> event) {
        log.info("Order Created topic received: {}", event);
        Integer paymentId;

        try {
            paymentId = paymentService.initiatePayment(event);
        } catch (RuntimeException ex) {
            log.error("Error occurred while initiating payment for order: {} | {}"
                    , event.get("orderId"), ex.getMessage());
            // Send Payment Failed Event
            sendPaymentEvent(event, "FAILED", "Payment Failed: " + ex.getMessage());
            return;
        }

        // Send Payment Success Event
        sendPaymentEvent(event, "SUCCESS", "Payment Completed: " + paymentId);


    }

    private void sendPaymentEvent(Map<String, String> event, String type, String message) {
        final String PAYMENT_INITIATED_TOPIC = "payment-initiated-topic";

        event.put("eventType", type);
        event.put("message", message);

        kafkaTemplate.send(
                PAYMENT_INITIATED_TOPIC,
                event.get("orderId"),
                event
        );

        log.info("Payment Initiated Event Published. OrderId: {}", event.get("orderId"));

    }
}
