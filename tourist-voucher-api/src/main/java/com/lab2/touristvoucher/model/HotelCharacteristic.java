package com.lab2.touristvoucher.model;

import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;

public record HotelCharacteristic(
        @NotNull(message = "Stars rating is required")
        @Min(value = 1, message = "Stars must be between 1 and 5")
        @Max(value = 5, message = "Stars must be between 1 and 5")
        Integer stars,
        String catering,  // HB, BB, Al
        @NotNull(message = "Room capacity is required")
        @Min(value = 1, message = "Room capacity must be 1, 2, or 3")
        @Max(value = 3, message = "Room capacity must be 1, 2, or 3")
        Integer roomCapacity,
        Boolean hasTv,
        Boolean hasAirConditioning
) {}
