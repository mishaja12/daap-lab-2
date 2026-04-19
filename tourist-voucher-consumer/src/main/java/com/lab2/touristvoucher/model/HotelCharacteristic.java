package com.lab2.touristvoucher.model;

public record HotelCharacteristic(
        Integer stars,
        String catering,
        Integer roomCapacity,
        Boolean hasTv,
        Boolean hasAirConditioning
) {}
