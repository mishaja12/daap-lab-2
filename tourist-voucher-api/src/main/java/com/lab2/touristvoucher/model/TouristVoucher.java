package com.lab2.touristvoucher.model;

import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;

import java.util.List;

public record TouristVoucher(
        @NotBlank(message = "Type is required")
        String type,  // weekend, excursion, rest, pilgrimage
        @NotBlank(message = "Country is required")
        String country,
        @NotNull(message = "Days count is required")
        @Min(value = 1, message = "Days must be at least 1")
        Integer daysCount,
        @NotNull(message = "Nights count is required")
        @Min(value = 0, message = "Nights must be non-negative")
        Integer nightsCount,
        @NotBlank(message = "Transport is required")
        String transport,  // avia, railway, auto, liner
        @NotEmpty(message = "At least one hotel characteristic is required")
        @Valid
        List<HotelCharacteristic> hotelCharacteristics,
        @NotNull(message = "Cost is required")
        @Valid
        Cost cost
) {}
