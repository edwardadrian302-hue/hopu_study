package com.hp.springboot_demo.bean;

public class TB_phone {
    private Integer phoneId;

    private String phoneName;

    private Double phoneOldPrice;

    private String phonePic;

    private Integer brandId;

    public Integer getPhoneId() {
        return phoneId;
    }

    public void setPhoneId(Integer phoneId) {
        this.phoneId = phoneId;
    }

    public String getPhoneName() {
        return phoneName;
    }

    public void setPhoneName(String phoneName) {
        this.phoneName = phoneName == null ? null : phoneName.trim();
    }

    public Double getPhoneOldPrice() {
        return phoneOldPrice;
    }

    public void setPhoneOldPrice(Double phoneOldPrice) {
        this.phoneOldPrice = phoneOldPrice;
    }

    public String getPhonePic() {
        return phonePic;
    }

    public void setPhonePic(String phonePic) {
        this.phonePic = phonePic == null ? null : phonePic.trim();
    }

    public Integer getBrandId() {
        return brandId;
    }

    public void setBrandId(Integer brandId) {
        this.brandId = brandId;
    }

    @Override
    public String toString() {
        return "TB_phone{" +
                "phoneId=" + phoneId +
                ", phoneName='" + phoneName + '\'' +
                ", phoneOldPrice=" + phoneOldPrice +
                ", phonePic='" + phonePic + '\'' +
                ", brandId=" + brandId +
                '}';
    }
}