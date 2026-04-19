package com.lab2.touristvoucher.controller;

import com.lab2.touristvoucher.model.TouristVoucher;
import com.lab2.touristvoucher.service.RabbitMqPublisher;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/vouchers")
public class TouristVoucherController {

    private final RabbitMqPublisher rabbitMqPublisher;

    public TouristVoucherController(RabbitMqPublisher rabbitMqPublisher) {
        this.rabbitMqPublisher = rabbitMqPublisher;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> createVoucher(@Valid @RequestBody TouristVoucher voucher) {
        rabbitMqPublisher.publish(voucher);
        return ResponseEntity
                .status(HttpStatus.ACCEPTED)
                .body(Map.of("status", "accepted", "message", "Voucher sent for processing"));
    }
}
