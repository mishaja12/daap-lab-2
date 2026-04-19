package com.lab2.touristvoucher.repository;

import com.lab2.touristvoucher.entity.TouristVoucherEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface TouristVoucherRepository extends JpaRepository<TouristVoucherEntity, Long> {

    @Query("SELECT v FROM TouristVoucherEntity v LEFT JOIN FETCH v.hotelCharacteristics")
    List<TouristVoucherEntity> findAllWithHotelCharacteristics();
}
