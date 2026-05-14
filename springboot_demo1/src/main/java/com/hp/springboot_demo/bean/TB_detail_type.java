package com.hp.springboot_demo.bean;

public class TB_detail_type {
    private Integer detailTypeId;

    private String detailTypeName;

    private Integer detailTypePageNum;

    public Integer getDetailTypeId() {
        return detailTypeId;
    }

    public void setDetailTypeId(Integer detailTypeId) {
        this.detailTypeId = detailTypeId;
    }

    public String getDetailTypeName() {
        return detailTypeName;
    }

    public void setDetailTypeName(String detailTypeName) {
        this.detailTypeName = detailTypeName == null ? null : detailTypeName.trim();
    }

    public Integer getDetailTypePageNum() {
        return detailTypePageNum;
    }

    public void setDetailTypePageNum(Integer detailTypePageNum) {
        this.detailTypePageNum = detailTypePageNum;
    }

    @Override
    public String toString() {
        return "TB_detail_type{" +
                "detailTypeId=" + detailTypeId +
                ", detailTypeName='" + detailTypeName + '\'' +
                ", detailTypePageNum=" + detailTypePageNum +
                '}';
    }
}