package com.lab2.touristvoucher.consumer;

import com.lab2.touristvoucher.entity.HotelCharacteristicEntity;
import com.lab2.touristvoucher.entity.TouristVoucherEntity;
import com.lab2.touristvoucher.model.Cost;
import com.lab2.touristvoucher.model.HotelCharacteristic;
import com.lab2.touristvoucher.model.TouristVoucher;
import com.lab2.touristvoucher.repository.TouristVoucherRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;

@Component
public class VoucherMessageConsumer {

    private static final Logger log = LoggerFactory.getLogger(VoucherMessageConsumer.class);

    private final TouristVoucherRepository voucherRepository;

    public VoucherMessageConsumer(TouristVoucherRepository voucherRepository) {
        this.voucherRepository = voucherRepository;
    }

    @RabbitListener(queues = "tourist-vouchers")
    public void receive(TouristVoucher voucher) {
        log.info("Received voucher: {} - {} ({} days)", voucher.type(), voucher.country(), voucher.daysCount());
        TouristVoucherEntity entity = mapToEntity(voucher);
        voucherRepository.save(entity);
        log.info("Saved voucher with id: {}", entity.getId());
    }

    private TouristVoucherEntity mapToEntity(TouristVoucher voucher) {
        TouristVoucherEntity entity = new TouristVoucherEntity();
        entity.setType(voucher.type());
        entity.setCountry(voucher.country());
        entity.setDaysCount(voucher.daysCount());
        entity.setNightsCount(voucher.nightsCount());
        entity.setTransport(voucher.transport());

        Cost cost = voucher.cost();
        if (cost != null) {
            entity.setCostAmount(cost.amount());
            entity.setCostIncludedServices(cost.includedServices());
        }

        List<HotelCharacteristicEntity> characteristics = new ArrayList<>();
        if (voucher.hotelCharacteristics() != null) {
            for (HotelCharacteristic hc : voucher.hotelCharacteristics()) {
                HotelCharacteristicEntity hcEntity = new HotelCharacteristicEntity(
                        entity,
                        hc.stars(),
                        hc.catering(),
                        hc.roomCapacity(),
                        hc.hasTv(),
                        hc.hasAirConditioning()
                );
                characteristics.add(hcEntity);
            }
        }
        entity.setHotelCharacteristics(characteristics);
        return entity;
    }
}
