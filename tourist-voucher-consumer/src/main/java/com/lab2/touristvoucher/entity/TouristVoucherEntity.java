package com.lab2.touristvoucher.entity;

import jakarta.persistence.*;
import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

@Entity
@Table(name = "tourist_vouchers")
public class TouristVoucherEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String type;

    @Column(nullable = false)
    private String country;

    @Column(nullable = false)
    private Integer daysCount;

    @Column(nullable = false)
    private Integer nightsCount;

    @Column(nullable = false)
    private String transport;

    @Column(name = "cost_amount", nullable = false, precision = 19, scale = 2)
    private BigDecimal costAmount;

    @Column(name = "cost_included_services")
    private String costIncludedServices;

    @OneToMany(mappedBy = "voucher", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<HotelCharacteristicEntity> hotelCharacteristics = new ArrayList<>();

    public TouristVoucherEntity() {}

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getType() { return type; }
    public void setType(String type) { this.type = type; }
    public String getCountry() { return country; }
    public void setCountry(String country) { this.country = country; }
    public Integer getDaysCount() { return daysCount; }
    public void setDaysCount(Integer daysCount) { this.daysCount = daysCount; }
    public Integer getNightsCount() { return nightsCount; }
    public void setNightsCount(Integer nightsCount) { this.nightsCount = nightsCount; }
    public String getTransport() { return transport; }
    public void setTransport(String transport) { this.transport = transport; }
    public BigDecimal getCostAmount() { return costAmount; }
    public void setCostAmount(BigDecimal costAmount) { this.costAmount = costAmount; }
    public String getCostIncludedServices() { return costIncludedServices; }
    public void setCostIncludedServices(String costIncludedServices) { this.costIncludedServices = costIncludedServices; }
    public List<HotelCharacteristicEntity> getHotelCharacteristics() { return hotelCharacteristics; }
    public void setHotelCharacteristics(List<HotelCharacteristicEntity> hotelCharacteristics) { this.hotelCharacteristics = hotelCharacteristics; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TouristVoucherEntity that = (TouristVoucherEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
