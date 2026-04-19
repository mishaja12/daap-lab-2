package com.lab2.touristvoucher.entity;

import com.fasterxml.jackson.annotation.JsonIgnore;
import jakarta.persistence.*;
import java.util.Objects;

@Entity
@Table(name = "hotel_characteristics")
public class HotelCharacteristicEntity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "voucher_id", nullable = false)
    @JsonIgnore
    private TouristVoucherEntity voucher;

    private Integer stars;
    private String catering;
    private Integer roomCapacity;
    private Boolean hasTv;
    private Boolean hasAirConditioning;

    public HotelCharacteristicEntity() {}

    public HotelCharacteristicEntity(TouristVoucherEntity voucher, Integer stars, String catering,
                                    Integer roomCapacity, Boolean hasTv, Boolean hasAirConditioning) {
        this.voucher = voucher;
        this.stars = stars;
        this.catering = catering;
        this.roomCapacity = roomCapacity;
        this.hasTv = hasTv;
        this.hasAirConditioning = hasAirConditioning;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public TouristVoucherEntity getVoucher() { return voucher; }
    public void setVoucher(TouristVoucherEntity voucher) { this.voucher = voucher; }
    public Integer getStars() { return stars; }
    public void setStars(Integer stars) { this.stars = stars; }
    public String getCatering() { return catering; }
    public void setCatering(String catering) { this.catering = catering; }
    public Integer getRoomCapacity() { return roomCapacity; }
    public void setRoomCapacity(Integer roomCapacity) { this.roomCapacity = roomCapacity; }
    public Boolean getHasTv() { return hasTv; }
    public void setHasTv(Boolean hasTv) { this.hasTv = hasTv; }
    public Boolean getHasAirConditioning() { return hasAirConditioning; }
    public void setHasAirConditioning(Boolean hasAirConditioning) { this.hasAirConditioning = hasAirConditioning; }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        HotelCharacteristicEntity that = (HotelCharacteristicEntity) o;
        return Objects.equals(id, that.id);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id);
    }
}
