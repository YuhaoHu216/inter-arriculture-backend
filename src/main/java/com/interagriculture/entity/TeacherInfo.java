package com.interagriculture.entity;

import java.io.Serializable;

/**
 * (TeacherInfo)实体类
 *
 * @author makejava
 * @since 2024-11-13 22:08:27
 */
public class TeacherInfo implements Serializable {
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

