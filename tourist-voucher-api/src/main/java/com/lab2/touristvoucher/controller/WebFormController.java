package com.lab2.touristvoucher.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class WebFormController {

    @GetMapping("/")
    public String form() {
        return "form";
    }
}
