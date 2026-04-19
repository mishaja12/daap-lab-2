package com.lab2.touristvoucher.controller;

import com.lab2.touristvoucher.entity.TouristVoucherEntity;
import com.lab2.touristvoucher.repository.TouristVoucherRepository;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

import java.util.List;

@Controller
public class VoucherWebController {

    private final TouristVoucherRepository voucherRepository;

    public VoucherWebController(TouristVoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @GetMapping("/")
    public String index(Model model) {
        List<TouristVoucherEntity> vouchers = voucherRepository.findAllWithHotelCharacteristics();
        model.addAttribute("vouchers", vouchers);
        return "vouchers";
    }
}
