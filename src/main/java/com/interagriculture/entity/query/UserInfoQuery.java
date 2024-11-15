package com.interagriculture.entity.query;

import java.io.Serializable;

/**
 * @author 10 2024/10/23
 */
public class UserInfoQuery implements Serializable {
    private static final long serialVersionUID = -44478778920504655L;
    private Integer id;
    /**
     * 用户id，学生填学号
     */
    private Integer studentId;
    /**
     * 姓名
     */
    private String name;
    /**
     * 专业：物联网2022
     */
    private String specialty;
    /**
     * 邮箱
     */
    private String email;
    /**
     * qq账号
     */
    private String qq;
    /**
     * 图片
     */
    private String picture;
    /**
     * 博客地址
     */
    private String blog;
    /**
     * 学习方向
     */
    private String direction;
    private String briInfo;

    public String getBriInfo() {
        return briInfo;
    }

    public void setBriInfo(String briInfo) {
        this.briInfo = briInfo;
    }

    private Integer pageNum = 0;
    private Integer pageSize = 5;
    private String orderBy = "id desc";

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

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

    public Integer getStudentId() {
        return studentId;
    }

    public void setStudentId(Integer studentId) {
        this.studentId = studentId;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getSpecialty() {
        return specialty;
    }

    public void setSpecialty(String specialty) {
        this.specialty = specialty;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getQq() {
        return qq;
    }

    public void setQq(String qq) {
        this.qq = qq;
    }

    public String getPicture() {
        return picture;
    }

    public void setPicture(String picture) {
        this.picture = picture;
    }

    public String getBlog() {
        return blog;
    }

    public void setBlog(String blog) {
        this.blog = blog;
    }

    public String getDirection() {
        return direction;
    }

    public void setDirection(String direction) {
        this.direction = direction;
    }

}
