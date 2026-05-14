package com.hp.springboot_demo.bean;

import java.util.List;

public class TB_brand {
    private Integer brandId;

    private String brandName;

    private List<TB_phone> phones;

    public Integer getBrandId() {
        return brandId;
    }

    public void setBrandId(Integer brandId) {
        this.brandId = brandId;
    }

    public String getBrandName() {
        return brandName;
    }

    public void setBrandName(String brandName) {
        this.brandName = brandName == null ? null : brandName.trim();
    }

    public List<TB_phone> getPhones() {
        return phones;
    }

    public void setPhones(List<TB_phone> phones) {
        this.phones = phones;
    }

    @Override
    public String toString() {
        return "TB_brand{" +
                "brandId=" + brandId +
                ", brandName='" + brandName + '\'' +
                '}';
    }
}