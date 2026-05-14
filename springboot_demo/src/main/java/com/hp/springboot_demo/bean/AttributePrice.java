package com.hp.springboot_demo.bean;

public class AttributePrice {
    private TB_phone_detail detail;
    private double price;

    public AttributePrice() {
    }

    public AttributePrice(TB_phone_detail detail, double price) {
        this.detail = detail;
        this.price = price;
    }

    public TB_phone_detail getDetail() {
        return detail;
    }

    public void setDetail(TB_phone_detail detail) {
        this.detail = detail;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "AttributePrice{" +
                "detail=" + detail +
                ", price=" + price +
                '}';
    }
}
