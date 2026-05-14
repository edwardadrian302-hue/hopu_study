package com.hp.springboot_demo.bean;

public class CartOne {
    private int rowid;
    private String remove_url;
    private String base_url="http://localhost:8888/images/";
    private String img;
    private String name;
    private double price;

    public CartOne() {
    }

    public CartOne(int rowid, String remove_url, String base_url, String img, String name, double price) {
        this.rowid = rowid;
        this.remove_url = remove_url;
        this.base_url = base_url;
        this.img = img;
        this.name = name;
        this.price = price;
    }

    public int getRowid() {
        return rowid;
    }

    public void setRowid(int rowid) {
        this.rowid = rowid;
    }

    public String getRemove_url() {
        return remove_url;
    }

    public void setRemove_url(String remove_url) {
        this.remove_url = remove_url;
    }

    public String getBase_url() {
        return base_url;
    }

    public void setBase_url(String base_url) {
        this.base_url = base_url;
    }

    public String getImg() {
        return img;
    }

    public void setImg(String img) {
        this.img = img;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public double getPrice() {
        return price;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    @Override
    public String toString() {
        return "CartOne{" +
                "rowid=" + rowid +
                ", remove_url='" + remove_url + '\'' +
                ", base_url='" + base_url + '\'' +
                ", img='" + img + '\'' +
                ", name='" + name + '\'' +
                ", price=" + price +
                '}';
    }
}
