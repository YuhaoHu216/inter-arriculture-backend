package com.interagriculture.entity.query;

import java.io.Serializable;

/**
 * @author 11 2024/11/14
 */
public class TeacherInfoQuery implements Serializable {
    private static final long serialVersionUID = 660703851085157537L;
    /**
     * 主键id
     */
    private Integer teacherId;
    /**
     * 指导老师
     */
    private String teacherName;
    /**
     * 头衔
     */
    private String title;
    /**
     * 基本信息
     */
    private String essentialInfo;
    /**
     * 照片 图片
     */
    private String picture;

    private Integer pageNum;
    private Integer pageSize;
    private String orderBy;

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

    public String getOrderBy() {
        return orderBy;
    }

    public void setOrderBy(String orderBy) {
        this.orderBy = orderBy;
    }

    public Integer getTeacherId() {
        return teacherId;
    }

    public void setTeacherId(Integer teacherId) {
        this.teacherId = teacherId;
    }

    public String getTeacherName() {
        return teacherName;
    }

    public void setTeacherName(String teacherName) {
        this.teacherName = teacherName;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getEssentialInfo() {
        return essentialInfo;
    }

    public void setEssentialInfo(String essentialInfo) {
        this.essentialInfo = essentialInfo;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }
}
