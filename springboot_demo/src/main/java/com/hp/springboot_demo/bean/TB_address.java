package com.hp.springboot_demo.bean;

public class TB_address {
    private Integer addressId;

    private String contactAddress;

    private String userTel;

    private String userName;

    private String detailAddress;

    private Integer userId;

    public Integer getAddressId() {
        return addressId;
    }

    public void setAddressId(Integer addressId) {
        this.addressId = addressId;
    }

    public String getContactAddress() {
        return contactAddress;
    }

    public void setContactAddress(String contactAddress) {
        this.contactAddress = contactAddress == null ? null : contactAddress.trim();
    }

    public String getUserTel() {
        return userTel;
    }

    public void setUserTel(String userTel) {
        this.userTel = userTel == null ? null : userTel.trim();
    }

    public String getUserName() {
        return userName;
    }

    public void setUserName(String userName) {
        this.userName = userName == null ? null : userName.trim();
    }

    public String getDetailAddress() {
        return detailAddress;
    }

    public void setDetailAddress(String detailAddress) {
        this.detailAddress = detailAddress == null ? null : detailAddress.trim();
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    @Override
    public String toString() {
        return "TB_address{" +
                "addressId=" + addressId +
                ", contactAddress='" + contactAddress + '\'' +
                ", userTel='" + userTel + '\'' +
                ", userName='" + userName + '\'' +
                ", detailAddress='" + detailAddress + '\'' +
                ", userId=" + userId +
                '}';
    }
}