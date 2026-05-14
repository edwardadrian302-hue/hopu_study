package com.hp.springboot_demo.bean;

import java.util.Date;

public class TB_order_user {
    private Integer orderId;

    private String orderNumber;

    private Double orderPrice;

    private Integer orderStatus;

    private Date orderTime;

    private Integer orderLockStatus;

    private String orderZfbName;

    private String orderZfbNumber;

    private Integer phoneId;

    private Integer userId;

    private Integer addressId;

    public Integer getOrderId() {
        return orderId;
    }

    public void setOrderId(Integer orderId) {
        this.orderId = orderId;
    }

    public String getOrderNumber() {
        return orderNumber;
    }

    public void setOrderNumber(String orderNumber) {
        this.orderNumber = orderNumber == null ? null : orderNumber.trim();
    }

    public Double getOrderPrice() {
        return orderPrice;
    }

    public void setOrderPrice(Double orderPrice) {
        this.orderPrice = orderPrice;
    }

    public Integer getOrderStatus() {
        return orderStatus;
    }

    public void setOrderStatus(Integer orderStatus) {
        this.orderStatus = orderStatus;
    }

    public Date getOrderTime() {
        return orderTime;
    }

    public void setOrderTime(Date orderTime) {
        this.orderTime = orderTime;
    }

    public Integer getOrderLockStatus() {
        return orderLockStatus;
    }

    public void setOrderLockStatus(Integer orderLockStatus) {
        this.orderLockStatus = orderLockStatus;
    }

    public String getOrderZfbName() {
        return orderZfbName;
    }

    public void setOrderZfbName(String orderZfbName) {
        this.orderZfbName = orderZfbName == null ? null : orderZfbName.trim();
    }

    public String getOrderZfbNumber() {
        return orderZfbNumber;
    }

    public void setOrderZfbNumber(String orderZfbNumber) {
        this.orderZfbNumber = orderZfbNumber == null ? null : orderZfbNumber.trim();
    }

    public Integer getPhoneId() {
        return phoneId;
    }

    public void setPhoneId(Integer phoneId) {
        this.phoneId = phoneId;
    }

    public Integer getUserId() {
        return userId;
    }

    public void setUserId(Integer userId) {
        this.userId = userId;
    }

    public Integer getAddressId() {
        return addressId;
    }

    public void setAddressId(Integer addressId) {
        this.addressId = addressId;
    }

    @Override
    public String toString() {
        return "TB_order_user{" +
                "orderId=" + orderId +
                ", orderNumber='" + orderNumber + '\'' +
                ", orderPrice=" + orderPrice +
                ", orderStatus=" + orderStatus +
                ", orderTime=" + orderTime +
                ", orderLockStatus=" + orderLockStatus +
                ", orderZfbName='" + orderZfbName + '\'' +
                ", orderZfbNumber='" + orderZfbNumber + '\'' +
                ", phoneId=" + phoneId +
                ", userId=" + userId +
                ", addressId=" + addressId +
                '}';
    }
}