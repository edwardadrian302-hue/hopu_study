package com.hp.springboot_demo.bean;

public class TB_phone_price_detail {
    private Integer phonePriceDetailId;

    private Double phoneDetailPrice;

    private Integer phoneId;

    private Integer phoneDetailId;

    public Integer getPhonePriceDetailId() {
        return phonePriceDetailId;
    }

    public void setPhonePriceDetailId(Integer phonePriceDetailId) {
        this.phonePriceDetailId = phonePriceDetailId;
    }

    public Double getPhoneDetailPrice() {
        return phoneDetailPrice;
    }

    public void setPhoneDetailPrice(Double phoneDetailPrice) {
        this.phoneDetailPrice = phoneDetailPrice;
    }

    public Integer getPhoneId() {
        return phoneId;
    }

    public void setPhoneId(Integer phoneId) {
        this.phoneId = phoneId;
    }

    public Integer getPhoneDetailId() {
        return phoneDetailId;
    }

    public void setPhoneDetailId(Integer phoneDetailId) {
        this.phoneDetailId = phoneDetailId;
    }

    @Override
    public String toString() {
        return "TB_phone_price_detail{" +
                "phonePriceDetailId=" + phonePriceDetailId +
                ", phoneDetailPrice=" + phoneDetailPrice +
                ", phoneId=" + phoneId +
                ", phoneDetailId=" + phoneDetailId +
                '}';
    }
}