package com.hp.springboot_demo.bean;

public class OrderTwo {
    private String username;
    private String pcd;
    private String address;
    private String mobile;
    private String uid;
    private String price;
    private String alipay_rname;
    private String alipay_uname;
    private String pid;
    private String flag;

    public OrderTwo() {
    }

    public OrderTwo(String username, String pcd, String address, String mobile, String uid, String price, String alipay_rname, String alipay_uname, String pid) {
        this.username = username;
        this.pcd = pcd;
        this.address = address;
        this.mobile = mobile;
        this.uid = uid;
        this.price = price;
        this.alipay_rname = alipay_rname;
        this.alipay_uname = alipay_uname;
        this.pid = pid;
    }

    public String getFlag() {
        return flag;
    }

    public void setFlag(String flag) {
        this.flag = flag;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getPcd() {
        return pcd;
    }

    public void setPcd(String pcd) {
        this.pcd = pcd;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }

    public String getMobile() {
        return mobile;
    }

    public void setMobile(String mobile) {
        this.mobile = mobile;
    }

    public String getUid() {
        return uid;
    }

    public void setUid(String uid) {
        this.uid = uid;
    }

    public String getPrice() {
        return price;
    }

    public void setPrice(String price) {
        this.price = price;
    }

    public String getAlipay_rname() {
        return alipay_rname;
    }

    public void setAlipay_rname(String alipay_rname) {
        this.alipay_rname = alipay_rname;
    }

    public String getAlipay_uname() {
        return alipay_uname;
    }

    public void setAlipay_uname(String alipay_uname) {
        this.alipay_uname = alipay_uname;
    }

    public String getPid() {
        return pid;
    }

    public void setPid(String pid) {
        this.pid = pid;
    }

    @Override
    public String toString() {
        return "OrderTwo{" +
                "username='" + username + '\'' +
                ", pcd='" + pcd + '\'' +
                ", address='" + address + '\'' +
                ", mobile='" + mobile + '\'' +
                ", uid='" + uid + '\'' +
                ", price='" + price + '\'' +
                ", alipay_rname='" + alipay_rname + '\'' +
                ", alipay_uname='" + alipay_uname + '\'' +
                ", pid='" + pid + '\'' +
                '}';
    }
}

