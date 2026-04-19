package com.lab2.touristvoucher.model;

import java.util.List;

public record TouristVoucher(
        String type,
        String country,
        Integer daysCount,
        Integer nightsCount,
        String transport,
        List<HotelCharacteristic> hotelCharacteristics,
        Cost cost
) {}
