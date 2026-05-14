package com.hp.springboot_demo.bean;

import java.util.ArrayList;
import java.util.List;

public class Total {
    //标志位
    private int flag;
    //总的项目数
    private long  cart_total_items;
    //总价格
    private double cart_total;

    private List<CartTotal> ctotal=new ArrayList<>();

    public Total() {
    }

    public Total(int flag, long cart_total_items, double cart_total, List<CartTotal> ctotal) {
        this.flag = flag;
        this.cart_total_items = cart_total_items;
        this.cart_total = cart_total;
        this.ctotal = ctotal;
    }

    public int getFlag() {
        return flag;
    }

    public void setFlag(int flag) {
        this.flag = flag;
    }

    public long getCart_total_items() {
        return cart_total_items;
    }

    public void setCart_total_items(long cart_total_items) {
        this.cart_total_items = cart_total_items;
    }

    public double getCart_total() {
        return cart_total;
    }

    public void setCart_total(double cart_total) {
        this.cart_total = cart_total;
    }

    public List<CartTotal> getCtotal() {
        return ctotal;
    }

    public void setCtotal(List<CartTotal> ctotal) {
        this.ctotal = ctotal;
    }

    @Override
    public String toString() {
        return "Total{" +
                "flag=" + flag +
                ", cart_total_items=" + cart_total_items +
                ", cart_total=" + cart_total +
                ", ctotal=" + ctotal +
                '}';
    }
}


