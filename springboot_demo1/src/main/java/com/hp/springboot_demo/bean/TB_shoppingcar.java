package com.hp.springboot_demo.bean;

public class TB_shoppingcar {
    private Integer shoppingcarId;

    private Double shoppingPrice;

    private Integer phoneId;

    private Integer userId;


    public TB_shoppingcar() {
    }

    public TB_shoppingcar(Integer shoppingcarId, Double shoppingPrice, Integer phoneId, Integer userId) {
        this.shoppingcarId = shoppingcarId;
        this.shoppingPrice = shoppingPrice;
        this.phoneId = phoneId;
        this.userId = userId;
    }

    public Integer getShoppingcarId() {
        return shoppingcarId;
    }

    public void setShoppingcarId(Integer shoppingcarId) {
        this.shoppingcarId = shoppingcarId;
    }

    public Double getShoppingPrice() {
        return shoppingPrice;
    }

    public void setShoppingPrice(Double shoppingPrice) {
        this.shoppingPrice = shoppingPrice;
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

    @Override
    public String toString() {
        return "TB_shoppingcar{" +
                "shoppingcarId=" + shoppingcarId +
                ", shoppingPrice=" + shoppingPrice +
                ", phoneId=" + phoneId +
                ", userId=" + userId +
                '}';
    }
}