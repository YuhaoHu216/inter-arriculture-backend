package com.interagriculture.entity;

import java.io.Serializable;

/**
 * (StudioInfo)实体类
 *
 * @author makejava
 * @since 2024-10-24 19:13:18
 */
public class StudioInfo implements Serializable {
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

