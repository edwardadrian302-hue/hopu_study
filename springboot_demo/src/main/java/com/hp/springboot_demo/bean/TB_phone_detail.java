package com.hp.springboot_demo.bean;

public class TB_phone_detail {
    private Integer phoneDetailId;

    private String phoneDetailName;

    private String phoneDetailDescribe;

    private Integer detailTypeId;

    public Integer getPhoneDetailId() {
        return phoneDetailId;
    }

    public void setPhoneDetailId(Integer phoneDetailId) {
        this.phoneDetailId = phoneDetailId;
    }

    public String getPhoneDetailName() {
        return phoneDetailName;
    }

    public void setPhoneDetailName(String phoneDetailName) {
        this.phoneDetailName = phoneDetailName == null ? null : phoneDetailName.trim();
    }

    public String getPhoneDetailDescribe() {
        return phoneDetailDescribe;
    }

    public void setPhoneDetailDescribe(String phoneDetailDescribe) {
        this.phoneDetailDescribe = phoneDetailDescribe == null ? null : phoneDetailDescribe.trim();
    }

    public Integer getDetailTypeId() {
        return detailTypeId;
    }

    public void setDetailTypeId(Integer detailTypeId) {
        this.detailTypeId = detailTypeId;
    }

    @Override
    public String toString() {
        return "TB_phone_detail{" +
                "phoneDetailId=" + phoneDetailId +
                ", phoneDetailName='" + phoneDetailName + '\'' +
                ", phoneDetailDescribe='" + phoneDetailDescribe + '\'' +
                ", detailTypeId=" + detailTypeId +
                '}';
    }
}