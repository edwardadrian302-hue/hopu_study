package com.hp.springboot_demo.bean;

import java.util.List;

public class Page {
    //每个页面的大小
    public static final int PAGE_SIZE=8;
    //页面总数
    private int pageCount;
    //当前页面数
    private int pageNo;
    //每个页面的显示数集合
    private List<?> pageData;

    public Page(int pageCount, int pageNo, List<?> pageData) {
        this.pageCount = pageCount;
        this.pageNo = pageNo;
        this.pageData = pageData;
    }

    public Page() {
    }

    public int getPageCount() {
        return pageCount;
    }

    public void setPageCount(int pageCount) {
        this.pageCount = pageCount;
    }

    public int getPageNo() {
        return pageNo;
    }

    public void setPageNo(int pageNo) {
        this.pageNo = pageNo;
    }

    public List<?> getPageData() {
        return pageData;
    }

    public void setPageData(List<?> pageData) {
        this.pageData = pageData;
    }

    @Override
    public String toString() {
        return "Page{" +
                "pageCount=" + pageCount +
                ", pageNo=" + pageNo +
                ", pageData=" + pageData +
                '}';
    }
}
