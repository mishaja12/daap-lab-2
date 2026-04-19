package com.lab2.touristvoucher.controller;

import com.lab2.touristvoucher.entity.TouristVoucherEntity;
import com.lab2.touristvoucher.repository.TouristVoucherRepository;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
@RequestMapping("/api/vouchers")
public class VoucherApiController {

    private final TouristVoucherRepository voucherRepository;

    public VoucherApiController(TouristVoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @GetMapping
    public List<TouristVoucherEntity> listVouchers() {
        return voucherRepository.findAllWithHotelCharacteristics();
    }
}
