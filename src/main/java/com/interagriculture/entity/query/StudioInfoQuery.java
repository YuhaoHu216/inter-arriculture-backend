package com.interagriculture.entity.query;

import java.io.Serializable;

/**
 * @author 11 2024/11/10
 */
public class StudioInfoQuery implements Serializable {
    private static final long serialVersionUID = -85464252850513180L;
    /**
     * 自增id
     */
    private Integer id;
    /**
     * 简介
     */
    private String briefIntroduction;
    /**
     * 地图，图片
     */
    private String picture;

    private String address;

    private Integer pageNum;
    private Integer pageSize;
    private Integer orderBy;

    public Integer getPageNum() {
        return pageNum;
    }

    public void setPageNum(Integer pageNum) {
        this.pageNum = pageNum;
    }

    public Integer getPageSize() {
        return pageSize;
    }

    public void setPageSize(Integer pageSize) {
        this.pageSize = pageSize;
    }

    public Integer getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(Integer orderBy) {
        this.orderBy = orderBy;
    }

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getBriefIntroduction() {
        return briefIntroduction;
    }

    public void setBriefIntroduction(String briefIntroduction) {
        this.briefIntroduction = briefIntroduction;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getAddress() {
        return address;
    }

    public void setAddress(String address) {
        this.address = address;
    }
}
