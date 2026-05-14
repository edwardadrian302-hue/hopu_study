package com.hp.springboot_demo.bean;

import java.util.ArrayList;
import java.util.List;

public class PhoneMake {
    private Object type;
    private List<AttributePrice> typeValue=new ArrayList<>();
    private double status;
    public static int x=0;
    public  int xlist=0;
    public PhoneMake() {
    }

    public PhoneMake(Object type, List<AttributePrice> typeValue, double status, int xlist) {
        this.type = type;
        this.typeValue = typeValue;
        this.status = status;
        this.xlist = xlist;
    }

    public Object getType() {
        return type;
    }

    public void setType(Object type) {
        this.type = type;
    }

    public List<AttributePrice> getTypeValue() {
        return typeValue;
    }

    public void setTypeValue(List<AttributePrice> typeValue) {
        this.typeValue = typeValue;
    }

    public double getStatus() {
        return status;
    }

    public void setStatus(double status) {
        this.status = status;
    }

    public static int getX() {
        return x;
    }

    public static void setX(int x) {
        PhoneMake.x = x;
    }

    public int getXlist() {
        return xlist;
    }

    public void setXlist(int xlist) {
        this.xlist = xlist;
    }

    @Override
    public String toString() {
        return "PhoneMake{" +
                "type=" + type +
                ", typeValue=" + typeValue +
                ", status=" + status +
                ", xlist=" + xlist +
                '}';
    }
}
